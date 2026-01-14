package com.sk.app.registrationapp.otp.entity;

import com.sk.app.registrationapp.user.entity.User;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class OtpToken {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private int otp;
    
    private LocalDateTime createdAt;
    
    @ManyToOne
    private User user;
}

