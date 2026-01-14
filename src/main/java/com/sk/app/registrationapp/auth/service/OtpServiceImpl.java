package com.sk.app.registrationapp.auth.service;

import com.sk.app.registrationapp.auth.util.JwtCookieUtil;
import com.sk.app.registrationapp.auth.util.JwtUtil;
import com.sk.app.registrationapp.otp.entity.OtpToken;
import com.sk.app.registrationapp.otp.repository.OtpRepository;
import com.sk.app.registrationapp.user.entity.User;
import com.sk.app.registrationapp.user.repository.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {
    
    private final OtpRepository otpRepo;
    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;
    private final JavaMailSender mailSender;
    private final JwtCookieUtil cookieUtil;
    
    @Override
    public boolean generateAndSendOtp(String username) {
        
        System.out.println("Generating OTP for: " + username);
        
        Optional<User> userOpt = userRepo.findByUsername(username);
        if (userOpt.isEmpty()) {
            System.out.println("User not found for username: " + username);
            return false;
        }
        
        User user = userOpt.get();
        
        // Generate 6-digit OTP
        int otp = new Random().nextInt(100000, 999999);
        System.out.println("Generated OTP: " + otp);
        
        // Delete old OTPs
        otpRepo.deleteByUser(user);
        
        // Save new OTP
        OtpToken token = new OtpToken();
        token.setUser(user);
        token.setOtp(otp);
        token.setCreatedAt(LocalDateTime.now());
        otpRepo.save(token);
        
        // Send email
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(user.getEmail());
            message.setSubject("Your OTP Code");
            message.setText(
                    "Hello " + user.getUsername() + ",\n\n" +
                            "Your OTP code is: " + otp + "\n" +
                            "This OTP is valid for 1 minute.\n\n" +
                            "If you did not request this, please ignore this email."
            );
            
            mailSender.send(message);
            System.out.println("OTP email sent successfully to " + user.getEmail());
            
        } catch (Exception e) {
            System.out.println("Failed to send OTP email");
            e.printStackTrace();
            return false;
        }
        
        return true;
    }
    
    @Override
    public void verifyAndAuthenticate(int otp, HttpServletResponse response) {
        
        OtpToken token = otpRepo.findByOtp(otp)
                .orElseThrow(() -> new RuntimeException("Invalid OTP"));
        
        // Check expiry (1 minute)
        long minutes = ChronoUnit.MINUTES.between(
                token.getCreatedAt(),
                LocalDateTime.now()
        );
        
        if (minutes > 1) {
            otpRepo.delete(token);
            throw new RuntimeException("OTP expired");
        }
        
        User user = token.getUser();
        
        String jwt = jwtUtil.generateToken(user);
        ResponseCookie cookie = cookieUtil.create(jwt);
        
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
        
        // Consume OTP
        otpRepo.delete(token);
    }
}
