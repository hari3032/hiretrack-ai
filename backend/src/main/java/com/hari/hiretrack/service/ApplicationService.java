package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.ApplicationDto;
import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.entity.Job;
import com.hari.hiretrack.entity.JobApplication;
import com.hari.hiretrack.entity.Stage;
import com.hari.hiretrack.exception.ResourceNotFoundException;
import com.hari.hiretrack.repository.JobApplicationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApplicationService {
    private final JobApplicationRepository applications;
    private final JobService jobService;
    private final AuditService audit;

    public ApplicationService(JobApplicationRepository applications, JobService jobService, AuditService audit) {
        this.applications = applications; this.jobService = jobService; this.audit = audit;
    }

    public DashboardDto.PageResponse<ApplicationDto.ApplicationResponse> list(String email, int page, int size) {
        Page<JobApplication> result = applications.findByCandidateEmail(email,
                PageRequest.of(page, size, Sort.by("updatedAt").descending()));
        return new DashboardDto.PageResponse<>(result.getContent().stream().map(this::toDto).toList(),
                result.getTotalElements(), result.getTotalPages(), page, size);
    }

    public List<ApplicationDto.ApplicationResponse> pipeline(String email) {
        return applications.findByCandidateEmailOrderByUpdatedAtDesc(email).stream().map(this::toDto).toList();
    }

    public ApplicationDto.ApplicationResponse create(ApplicationDto.ApplicationRequest r, String email) {
        jobService.find(r.jobId());
        Stage stage = r.stage() == null ? Stage.SAVED : r.stage();
        JobApplication app = applications.save(new JobApplication(r.jobId(), email, stage,
                r.appliedDate(), r.followUpDate(), r.notes(), r.matchScore()));
        audit.log(email, "CREATED", "Application", app.getId(), "Stage " + stage);
        return toDto(app);
    }

    public ApplicationDto.ApplicationResponse updateStage(Long id, ApplicationDto.StageUpdateRequest r, String email) {
        JobApplication app = findOwned(id, email);
        Stage old = app.getStage();
        app.setStage(r.stage());
        if (r.notes() != null && !r.notes().isBlank()) app.setNotes(r.notes());
        app.setUpdatedAt(LocalDateTime.now());
        audit.log(email, "STAGE_CHANGED", "Application", id, old + " -> " + r.stage());
        return toDto(applications.save(app));
    }

    public ApplicationDto.ApplicationResponse update(Long id, ApplicationDto.ApplicationRequest r, String email) {
        JobApplication app = findOwned(id, email);
        if (r.stage() != null) app.setStage(r.stage());
        app.setAppliedDate(r.appliedDate()); app.setFollowUpDate(r.followUpDate());
        app.setNotes(r.notes()); app.setMatchScore(r.matchScore());
        app.setUpdatedAt(LocalDateTime.now());
        audit.log(email, "UPDATED", "Application", id, app.getStage().name());
        return toDto(applications.save(app));
    }

    public void delete(Long id, String email) {
        applications.delete(findOwned(id, email));
        audit.log(email, "DELETED", "Application", id, "");
    }

    private JobApplication findOwned(Long id, String email) {
        JobApplication app = applications.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
        if (!app.getCandidateEmail().equals(email)) {
            throw new IllegalArgumentException("Application belongs to another candidate");
        }
        return app;
    }

    public ApplicationDto.ApplicationResponse toDto(JobApplication a) {
        Job job = jobService.find(a.getJobId());
        return new ApplicationDto.ApplicationResponse(a.getId(), a.getJobId(), job.getCompany(),
                job.getTitle(), job.getLocation(), a.getStage(), a.getAppliedDate(),
                a.getFollowUpDate(), a.getNotes(), a.getMatchScore());
    }
}

