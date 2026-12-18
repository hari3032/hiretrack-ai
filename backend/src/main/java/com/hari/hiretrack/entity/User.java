package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String name;
    @NotBlank @Email @Column(unique = true) private String email;
    /** PBKDF2 hash (never plain text). See PasswordHasher. */
    @NotBlank private String passwordHash;
    @Enumerated(EnumType.STRING) @NotNull private Role role = Role.CANDIDATE;
    private String location;
    /** Comma-separated candidate skills, e.g. "Core Java, Spring Boot, Selenium". */
    @Column(length = 1000) private String skills;
    private LocalDateTime createdAt = LocalDateTime.now();

    public User() {}
    public User(String name, String email, String passwordHash, Role role, String location, String skills) {
        this.name = name; this.email = email; this.passwordHash = passwordHash;
        this.role = role; this.location = location; this.skills = skills;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String v) { name = v; }
    public String getEmail() { return email; } public void setEmail(String v) { email = v; }
    public String getPasswordHash() { return passwordHash; } public void setPasswordHash(String v) { passwordHash = v; }
    public Role getRole() { return role; } public void setRole(Role v) { role = v; }
    public String getLocation() { return location; } public void setLocation(String v) { location = v; }
    public String getSkills() { return skills; } public void setSkills(String v) { skills = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
}

