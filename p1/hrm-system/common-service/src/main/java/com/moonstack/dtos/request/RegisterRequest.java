package com.moonstack.dtos.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Builder
public class RegisterRequest {
    private String email;
    private String password;
    private Set<String> roles;
}