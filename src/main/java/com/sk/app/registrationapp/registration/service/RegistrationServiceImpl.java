package com.sk.app.registrationapp.registration.service;

import com.sk.app.registrationapp.registration.dto.RegisterRequestDTO;
import com.sk.app.registrationapp.user.entity.Role;
import com.sk.app.registrationapp.user.entity.User;
import com.sk.app.registrationapp.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void register(RegisterRequestDTO dto) {
        
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEmail(dto.getEmail());
        user.setAge(dto.getAge());
        user.setRole(Role.USER);
        
        userRepository.save(user);
    }
}

