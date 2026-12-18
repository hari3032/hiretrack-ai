package com.hari.hiretrack.dto;

import com.hari.hiretrack.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDto {
    public record RegisterRequest(@NotBlank String name, @NotBlank @Email String email,
                                  @NotBlank @Size(min = 6, message = "Password must be at least 6 characters") String password,
                                  Role role, String location, String skills) {}
    public record LoginRequest(@NotBlank @Email String email, @NotBlank String password) {}
    public record AuthResponse(String token, String name, String email, Role role, String location, String skills) {}
    public record ProfileResponse(Long id, String name, String email, Role role, String location, String skills) {}
}

