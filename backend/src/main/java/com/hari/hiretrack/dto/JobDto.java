package com.hari.hiretrack.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class JobDto {
    public record JobRequest(@NotBlank String company, @NotBlank String title, @NotBlank String location,
                             String experience, Double salaryMinLpa, Double salaryMaxLpa,
                             String skillsRequired, LocalDate deadline, String sourceLink, String description) {}
    public record JobResponse(Long id, String company, String title, String location, String experience,
                              Double salaryMinLpa, Double salaryMaxLpa, String skillsRequired,
                              LocalDate deadline, String sourceLink, String description, String postedBy) {}
}

