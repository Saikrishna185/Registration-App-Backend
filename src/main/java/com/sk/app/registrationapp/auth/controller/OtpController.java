package com.sk.app.registrationapp.auth.controller;

import com.sk.app.registrationapp.auth.dto.OtpRequest;
import com.sk.app.registrationapp.auth.service.OtpService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController {
    
    private final OtpService otpService;
    
    @PostMapping("/verify")
    public ResponseEntity<?> verifyOtp(@RequestBody OtpRequest request,
                                       HttpServletResponse response) {
        int otp = request.getOtp();
        otpService.verifyAndAuthenticate(otp, response);
        
        return ResponseEntity.ok(Map.of("message", "Login successful"));
    }
}
