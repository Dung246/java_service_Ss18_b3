package com.example.java_service_ss18_b3.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}