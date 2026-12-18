package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.AuthDto;
import com.hari.hiretrack.service.AuthService;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {
    private final AuthService auth;
    public AuthController(AuthService auth) { this.auth = auth; }

    @GetMapping("/health")
    public Map<String, String> health() { return Map.of("status", "UP", "app", "HireTrack AI"); }

    @PostMapping("/auth/register")
    public ResponseEntity<AuthDto.AuthResponse> register(@Valid @RequestBody AuthDto.RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(auth.register(request));
    }

    @PostMapping("/auth/login")
    public AuthDto.AuthResponse login(@Valid @RequestBody AuthDto.LoginRequest request) {
        return auth.login(request);
    }

    @GetMapping("/auth/profile")
    public AuthDto.ProfileResponse profile(HttpServletRequest request) {
        return auth.profile((String) request.getAttribute("userEmail"));
    }
}

