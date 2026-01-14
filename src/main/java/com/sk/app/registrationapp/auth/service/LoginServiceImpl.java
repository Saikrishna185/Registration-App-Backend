package com.sk.app.registrationapp.auth.service;

import com.sk.app.registrationapp.user.entity.User;
import com.sk.app.registrationapp.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {
    
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final OtpService otpService;
    
    @Override
    public void validateCredentials(String username, String password) {
        
        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!encoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
    }
    
    @Override
    public void triggerOtp(String username) {
        otpService.generateAndSendOtp(username);
    }
}
