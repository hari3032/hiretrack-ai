package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.ApplicationDto;
import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.service.ApplicationService;
import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applications;
    public ApplicationController(ApplicationService applications) { this.applications = applications; }

    @GetMapping
    public DashboardDto.PageResponse<ApplicationDto.ApplicationResponse> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size, HttpServletRequest http) {
        return applications.list(email(http), page, size);
    }

    @GetMapping("/pipeline")
    public List<ApplicationDto.ApplicationResponse> pipeline(HttpServletRequest http) {
        return applications.pipeline(email(http));
    }

    @PostMapping
    public ResponseEntity<ApplicationDto.ApplicationResponse> create(
            @Valid @RequestBody ApplicationDto.ApplicationRequest request, HttpServletRequest http) {
        return ResponseEntity.status(HttpStatus.CREATED).body(applications.create(request, email(http)));
    }

    @PatchMapping("/{id}/stage")
    public ApplicationDto.ApplicationResponse updateStage(@PathVariable Long id,
            @Valid @RequestBody ApplicationDto.StageUpdateRequest request, HttpServletRequest http) {
        return applications.updateStage(id, request, email(http));
    }

    @PutMapping("/{id}")
    public ApplicationDto.ApplicationResponse update(@PathVariable Long id,
            @RequestBody ApplicationDto.ApplicationRequest request, HttpServletRequest http) {
        return applications.update(id, request, email(http));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, HttpServletRequest http) {
        applications.delete(id, email(http));
        return ResponseEntity.noContent().build();
    }

    private String email(HttpServletRequest http) { return (String) http.getAttribute("userEmail"); }
}

