package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.AuthDto;
import com.hari.hiretrack.entity.Role;
import com.hari.hiretrack.entity.User;
import com.hari.hiretrack.repository.UserRepository;
import com.hari.hiretrack.security.JwtUtil;
import com.hari.hiretrack.security.PasswordHasher;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository users;
    private final JwtUtil jwtUtil;
    private final AuditService audit;

    public AuthService(UserRepository users, JwtUtil jwtUtil, AuditService audit) {
        this.users = users; this.jwtUtil = jwtUtil; this.audit = audit;
    }

    public AuthDto.AuthResponse register(AuthDto.RegisterRequest request) {
        if (users.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email already registered");
        }
        Role role = request.role() == null ? Role.CANDIDATE : request.role();
        User user = users.save(new User(request.name(), request.email(),
                PasswordHasher.hash(request.password()), role, request.location(), request.skills()));
        audit.log(user.getEmail(), "REGISTERED", "User", user.getId(), role.name());
        return toResponse(user);
    }

    public AuthDto.AuthResponse login(AuthDto.LoginRequest request) {
        User user = users.findByEmail(request.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        if (!PasswordHasher.matches(request.password(), user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        audit.log(user.getEmail(), "LOGGED_IN", "User", user.getId(), user.getRole().name());
        return toResponse(user);
    }

    public AuthDto.ProfileResponse profile(String email) {
        User user = users.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return new AuthDto.ProfileResponse(user.getId(), user.getName(), user.getEmail(),
                user.getRole(), user.getLocation(), user.getSkills());
    }

    private AuthDto.AuthResponse toResponse(User user) {
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new AuthDto.AuthResponse(token, user.getName(), user.getEmail(),
                user.getRole(), user.getLocation(), user.getSkills());
    }
}

