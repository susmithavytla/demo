package com.commercesaas.service;

import com.commercesaas.dto.AuthResponse;
import com.commercesaas.dto.LoginRequest;
import com.commercesaas.dto.SignUpRequest;

public interface AuthService {

    AuthResponse signUp(SignUpRequest request);
    AuthResponse login(LoginRequest request);
}
