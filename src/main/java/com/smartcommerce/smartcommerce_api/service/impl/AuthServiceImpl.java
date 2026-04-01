package com.smartcommerce.smartcommerce_api.service.impl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.smartcommerce.smartcommerce_api.dto.AuthResponse;
import com.smartcommerce.smartcommerce_api.dto.LoginRequest;
import com.smartcommerce.smartcommerce_api.dto.RegisterRequest;
import com.smartcommerce.smartcommerce_api.entity.User;
import com.smartcommerce.smartcommerce_api.enums.Role;
import com.smartcommerce.smartcommerce_api.repository.UserRepository;
import com.smartcommerce.smartcommerce_api.security.JwtService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl {

	private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // 🔐 Register
    public AuthResponse register(RegisterRequest request) {

        log.info("Registering user: {}", request.getEmail());

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        String token = jwtService.generateAccessToken(user);

        return AuthResponse.builder()
                .accessToken(token)
                .build();
    }

    // 🔐 Login
    public AuthResponse login(LoginRequest request) {

        log.info("Authenticating user: {}", request.getEmail());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateAccessToken(user);

        return AuthResponse.builder()
                .accessToken(token)
                .build();
    }
}
