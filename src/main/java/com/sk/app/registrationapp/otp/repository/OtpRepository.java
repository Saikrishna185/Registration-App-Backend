package com.sk.app.registrationapp.otp.repository;

import com.sk.app.registrationapp.otp.entity.OtpToken;
import com.sk.app.registrationapp.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpToken, Long> {
    
    Optional<OtpToken> findByOtp(int otp);
    
    void deleteByUser(User user);
    
}
