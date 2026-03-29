package com.minetrace.minetrace.controller;

import com.minetrace.minetrace.dto.request.LoginRequest;
import com.minetrace.minetrace.dto.request.RegisterRequest;
import com.minetrace.minetrace.dto.response.ApiResponse;
import com.minetrace.minetrace.dto.response.AuthResponse;
import com.minetrace.minetrace.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody RegisterRequest request) {
        AuthResponse authResponse = authService.register(request);
        ApiResponse<AuthResponse> body = new ApiResponse<>(true, "User registered successfully", authResponse);
        return ResponseEntity.ok(body);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        AuthResponse authResponse = authService.login(request);
        ApiResponse<AuthResponse> body = new ApiResponse<>(true, "Login successful", authResponse);
        return ResponseEntity.ok(body);
    }
}
