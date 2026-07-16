package com.commercesaas.service;

import com.commercesaas.dto.AuthResponse;
import com.commercesaas.dto.LoginRequest;
import com.commercesaas.dto.SignUpRequest;
import com.commercesaas.entity.User;
import com.commercesaas.entity.UserRepository;
import com.commercesaas.web.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.UUID;



@Service
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwt;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwt) {
        this.userRepository = userRepository;
        this.passwordEncoder= passwordEncoder;
        this.jwt=jwt;
    }
    @Override
    public AuthResponse signUp(SignUpRequest request) {

        if(userRepository.findByEmail(request.getEmail()).isPresent()) {
            return new AuthResponse("Email already exists",null);
        }

        User user = new User();

        user.setBusinessName(request.getBusinessName());
        user.setEmail(request.getEmail());
        String hashedPassword =
                passwordEncoder.encode(request.getPassword());
        // plain password for now
        user.setPassword(hashedPassword);
        user.setBusinessId(UUID.randomUUID().toString());
        userRepository.save(user);

        return new AuthResponse("Signup successful",null);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!matches) {
            throw new RuntimeException("Invalid password");
        }
        String token = jwt.generateToken(request.getEmail(),user.getBusinessId(),"BUSINESS_OWNER");

        return new AuthResponse("Login successful",token);
    }
}
