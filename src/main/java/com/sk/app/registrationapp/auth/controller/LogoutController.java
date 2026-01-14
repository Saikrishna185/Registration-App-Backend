package com.sk.app.registrationapp.auth.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/logout")
public class LogoutController {
    
    @PostMapping
    public ResponseEntity<?> logout(HttpServletResponse response) {
        
        ResponseCookie cookie = ResponseCookie
                .from("AUTH_TOKEN", "")
                .maxAge(0)
                .path("/")
                .httpOnly(true)
                .build();
        
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        
        return ResponseEntity.ok(Map.of("message", "Logged out"));
    }
}
