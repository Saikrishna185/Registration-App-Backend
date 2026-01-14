package com.sk.app.registrationapp.auth.controller;

import com.sk.app.registrationapp.auth.dto.LoginRequest;
import com.sk.app.registrationapp.auth.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {
    
    private final LoginService loginService;
    
    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        System.out.println("Login request received for username: " + request.getUsername());
        String username = request.getUsername();
        String password = request.getPassword();
        loginService.validateCredentials(username, password);
        loginService.triggerOtp(username);
        
        return ResponseEntity.ok(Map.of("message", "OTP sent"));
    }
}
