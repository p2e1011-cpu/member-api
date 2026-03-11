package com.example.memberapi.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.EnvironmentPostProcessor;
import org.springframework.core.Ordered;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ssm.SsmClient;
import software.amazon.awssdk.services.ssm.model.GetParametersByPathRequest;
import software.amazon.awssdk.services.ssm.model.Parameter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParameterStoreEnvironmentPostProcessor implements EnvironmentPostProcessor, Ordered {

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        System.out.println("=== ParameterStoreEnvironmentPostProcessor START ===");

        String[] activeProfiles = environment.getActiveProfiles();
        boolean prod = false;
        for (String profile : activeProfiles) {
            if ("prod".equals(profile)) {
                prod = true;
                break;
            }
        }

        System.out.println("activeProfiles = " + String.join(",", activeProfiles));

        if (!prod) {
            System.out.println("prod profile 아님 -> 종료");
            return;
        }

        String prefix = environment.getProperty("aws.parameterstore.prefix", "/member-api/prod");
        System.out.println("prefix = " + prefix);

        try (SsmClient ssmClient = SsmClient.builder()
                .region(Region.AP_NORTHEAST_2)
                .build()) {

            GetParametersByPathRequest request = GetParametersByPathRequest.builder()
                    .path(prefix)
                    .recursive(true)
                    .withDecryption(true)
                    .build();

            List<Parameter> parameters = ssmClient.getParametersByPathPaginator(request)
                    .stream()
                    .flatMap(r -> r.parameters().stream())
                    .toList();

            System.out.println("parameter count = " + parameters.size());

            Map<String, Object> map = new HashMap<>();

            for (Parameter parameter : parameters) {
                String name = parameter.name();
                String key = name.replace(prefix + "/", "");
                map.put(key, parameter.value());

                System.out.println("loaded key = " + key);

                if ("team-name".equals(key)) {
                    map.put("info.team-name", parameter.value());
                }
            }

            environment.getPropertySources().addFirst(new MapPropertySource("ssm-parameter-store", map));
            System.out.println("=== ParameterStoreEnvironmentPostProcessor END ===");

        } catch (Exception e) {
            System.out.println("=== ParameterStoreEnvironmentPostProcessor ERROR ===");
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}
