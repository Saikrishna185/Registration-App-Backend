package com.sk.app.registrationapp.registration.dto;

import lombok.Data;

@Data
public class RegisterRequestDTO {
    private String username;
    private String password;
    private String email;
    private int age;
}
