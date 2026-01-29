package com.example.LocatorApp.service;

import com.example.LocatorApp.dto.LoginRequest;
import com.example.LocatorApp.dto.RegisterRequest;
import com.example.LocatorApp.dto.UserResponse;
import com.example.LocatorApp.entity.User;
import com.example.LocatorApp.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private static final String MESSAGE_EMAIL_ALREADY_REGISTERED = "Email already registered";
    private static final String MESSAGE_INVALID_CREDENTIALS = "Invalid email or password";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmailAddress(request.getEmailAddress())) {
            throw new IllegalArgumentException(MESSAGE_EMAIL_ALREADY_REGISTERED);
        }
        String passwordHash = passwordEncoder.encode(request.getPassword());
        User user = new User(request.getEmailAddress(), passwordHash);
        user = userRepository.save(user);
        return UserResponse.from(user);
    }

    public UserResponse login(LoginRequest request) {
        User user = userRepository.findByEmailAddress(request.getEmailAddress())
                .orElseThrow(() -> new IllegalArgumentException(MESSAGE_INVALID_CREDENTIALS));
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new IllegalArgumentException(MESSAGE_INVALID_CREDENTIALS);
        }
        return UserResponse.from(user);
    }
}
