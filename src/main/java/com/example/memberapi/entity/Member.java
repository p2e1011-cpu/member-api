package com.example.memberapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;
    private String mbti;

    public static Member create(String name, Integer age, String mbti) {
        return Member.builder()
                .name(name)
                .age(age)
                .mbti(mbti)
                .build();
    }

    @Column(name = "profile_image_key")
    private String profileImageKey;

    public void updateProfileImageKey(String profileImageKey) {
        this.profileImageKey = profileImageKey;
    }
}
