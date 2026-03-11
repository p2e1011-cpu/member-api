package com.example.memberapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationEnvironmentPreparedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.ssm.SsmClient;
import software.amazon.awssdk.services.ssm.model.GetParametersByPathRequest;
import software.amazon.awssdk.services.ssm.model.Parameter;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@SpringBootApplication
public class MemberApiApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(MemberApiApplication.class);

        app.addListeners((ApplicationListener<ApplicationEnvironmentPreparedEvent>) event -> {
            ConfigurableEnvironment environment = event.getEnvironment();

            boolean prod = Arrays.asList(environment.getActiveProfiles()).contains("prod");
            System.out.println("=== ENV PREPARED EVENT START ===");
            System.out.println("activeProfiles = " + Arrays.toString(environment.getActiveProfiles()));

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

                environment.getPropertySources()
                        .addFirst(new MapPropertySource("ssm-parameter-store", map));

                System.out.println("=== ENV PREPARED EVENT END ===");

            } catch (Exception e) {
                System.out.println("=== ENV PREPARED EVENT ERROR ===");
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        });

        app.run(args);
    }
}
