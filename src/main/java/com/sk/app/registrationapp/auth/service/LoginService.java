package com.sk.app.registrationapp.auth.service;

public interface LoginService {
    void validateCredentials(String username, String password);
    void triggerOtp(String username);
}
