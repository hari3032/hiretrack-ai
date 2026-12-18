package com.hari.hiretrack.dto;

import com.hari.hiretrack.entity.Stage;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ApplicationDto {
    public record ApplicationRequest(@NotNull Long jobId, Stage stage, LocalDate appliedDate,
                                     LocalDate followUpDate, String notes, Integer matchScore) {}
    public record StageUpdateRequest(@NotNull Stage stage, String notes) {}
    public record ApplicationResponse(Long id, Long jobId, String company, String jobTitle, String location,
                                      Stage stage, LocalDate appliedDate, LocalDate followUpDate,
                                      String notes, Integer matchScore) {}
}

