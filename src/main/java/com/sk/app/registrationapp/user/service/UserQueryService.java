package com.sk.app.registrationapp.user.service;

import com.sk.app.registrationapp.user.entity.User;
import com.sk.app.registrationapp.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserQueryService {
    
    private final UserRepository userRepository;
    
    /**
     * Fetch current logged-in user using username
     */
    public User getCurrentUser(String username) {
        
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}

