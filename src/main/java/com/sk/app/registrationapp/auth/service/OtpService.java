package com.sk.app.registrationapp.auth.service;

import jakarta.servlet.http.HttpServletResponse;

public interface OtpService {
    
    boolean generateAndSendOtp(String username);
    
    void verifyAndAuthenticate(int otp, HttpServletResponse response);
    
}
