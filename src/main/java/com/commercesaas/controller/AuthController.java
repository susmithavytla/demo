package com.commercesaas.controller;

import com.commercesaas.dto.AuthResponse;
import com.commercesaas.dto.LoginRequest;
import com.commercesaas.dto.SignUpRequest;
import com.commercesaas.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService=authService;
    }

    @PostMapping("/signup")
    public AuthResponse signUp(@RequestBody SignUpRequest signUpRequest){
        return authService.signUp(signUpRequest);

    }
    @GetMapping("/test")
    public String test() {
        return "working";
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest loginRequest) {

        return authService.login(loginRequest);
    }

}
