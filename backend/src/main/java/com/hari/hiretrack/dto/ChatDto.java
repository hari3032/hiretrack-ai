package com.hari.hiretrack.dto;

import jakarta.validation.constraints.NotBlank;

public class ChatDto {
    public record ChatRequest(@NotBlank String message, String context) {}
    /** mode: "spring-ai" when a real model answered, "built-in-assistant" for the offline fallback. */
    public record ChatResponse(String reply, String mode) {}
}

