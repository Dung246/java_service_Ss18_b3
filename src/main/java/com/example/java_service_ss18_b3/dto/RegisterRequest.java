package com.example.java_service_ss18_b3.dto;

import com.example.java_service_ss18_b3.entity.Role;
import lombok.Data;

@Data
public class RegisterRequest {

    private String username;
    private String password;

    private Role role;
}