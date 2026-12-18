package com.hari.hiretrack.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class WalkInDto {
    public record WalkInRequest(@NotBlank String company, @NotBlank String role, LocalDate driveDate,
                                String reportingTime, @NotBlank String city, String venue,
                                String eligibility, String documents, String status) {}
    public record WalkInResponse(Long id, String company, String role, LocalDate driveDate,
                                 String reportingTime, String city, String venue,
                                 String eligibility, String documents, String status) {}
}

