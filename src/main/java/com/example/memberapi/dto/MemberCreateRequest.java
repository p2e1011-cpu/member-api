package com.example.memberapi.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class MemberCreateRequest {
    private String name;
    private Integer age;
    private String mbti;
}