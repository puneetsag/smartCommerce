package com.smartcommerce.smartcommerce_api.service;

import org.springframework.stereotype.Service;

import com.smartcommerce.smartcommerce_api.dto.AuthResponse;
import com.smartcommerce.smartcommerce_api.dto.LoginRequest;
import com.smartcommerce.smartcommerce_api.dto.RegisterRequest;

@Service
public interface AuthService {

    // 🔐 Register
    public AuthResponse register(RegisterRequest request);

    // 🔐 Login
    public AuthResponse login(LoginRequest request);
}
