package com.hari.hiretrack.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.dto.JobDto;
import com.hari.hiretrack.service.JobService;

@RestController
@RequestMapping("/api/jobs")
public class JobController {
    private final JobService jobs;
    public JobController(JobService jobs) { this.jobs = jobs; }

    @GetMapping
    public DashboardDto.PageResponse<JobDto.JobResponse> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "deadline") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        return jobs.list(q, location, page, size, sortBy, direction);
    }

    @GetMapping("/{id}")
    public JobDto.JobResponse get(@PathVariable Long id) { return jobs.get(id); }

    @PostMapping
    public ResponseEntity<JobDto.JobResponse> create(@Valid @RequestBody JobDto.JobRequest request,
                                                     HttpServletRequest http) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(jobs.create(request, (String) http.getAttribute("userEmail")));
    }

    @PutMapping("/{id}")
    public JobDto.JobResponse update(@PathVariable Long id, @Valid @RequestBody JobDto.JobRequest request,
                                     HttpServletRequest http) {
        return jobs.update(id, request, (String) http.getAttribute("userEmail"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, HttpServletRequest http) {
        jobs.delete(id, (String) http.getAttribute("userEmail"), (String) http.getAttribute("userRole"));
        return ResponseEntity.noContent().build();
    }
}

