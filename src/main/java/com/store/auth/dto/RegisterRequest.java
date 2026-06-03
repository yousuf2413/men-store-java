package com.store.auth.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class RegisterRequest {
    
    @NotBlank
    private String firstName;
    
    @NotBlank
    private String lastName;
    
    @Email
    private String email;
    
    @Size(min = 8)
    private String password;
}