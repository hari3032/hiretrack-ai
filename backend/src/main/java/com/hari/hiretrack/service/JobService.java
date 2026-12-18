package com.hari.hiretrack.service;

import com.hari.hiretrack.dto.DashboardDto;
import com.hari.hiretrack.dto.JobDto;
import com.hari.hiretrack.entity.Job;
import com.hari.hiretrack.exception.ResourceNotFoundException;
import com.hari.hiretrack.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class JobService {
    private final JobRepository jobs;
    private final AuditService audit;

    public JobService(JobRepository jobs, AuditService audit) { this.jobs = jobs; this.audit = audit; }

    public DashboardDto.PageResponse<JobDto.JobResponse> list(String q, String location,
            int page, int size, String sortBy, String direction) {
        Sort sort = "desc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Page<Job> result = jobs.search(emptyToNull(q), emptyToNull(location),
                PageRequest.of(page, size, sort));
        return new DashboardDto.PageResponse<>(result.getContent().stream().map(this::toDto).toList(),
                result.getTotalElements(), result.getTotalPages(), page, size);
    }

    public JobDto.JobResponse get(Long id) { return toDto(find(id)); }

    public JobDto.JobResponse create(JobDto.JobRequest r, String actor) {
        Job job = jobs.save(new Job(r.company(), r.title(), r.location(), r.experience(),
                r.salaryMinLpa(), r.salaryMaxLpa(), r.skillsRequired(), r.deadline(),
                r.sourceLink(), r.description(), actor));
        audit.log(actor, "CREATED", "Job", job.getId(), job.getCompany() + " - " + job.getTitle());
        return toDto(job);
    }

    public JobDto.JobResponse update(Long id, JobDto.JobRequest r, String actor) {
        Job job = find(id);
        job.setCompany(r.company()); job.setTitle(r.title()); job.setLocation(r.location());
        job.setExperience(r.experience()); job.setSalaryMinLpa(r.salaryMinLpa());
        job.setSalaryMaxLpa(r.salaryMaxLpa()); job.setSkillsRequired(r.skillsRequired());
        job.setDeadline(r.deadline()); job.setSourceLink(r.sourceLink());
        job.setDescription(r.description());
        audit.log(actor, "UPDATED", "Job", id, job.getCompany());
        return toDto(jobs.save(job));
    }

    public void delete(Long id, String actor, String role) {
        if (!"ADMIN".equals(role) && !"RECRUITER".equals(role)) {
            throw new IllegalArgumentException("Only Recruiter/Admin can delete jobs");
        }
        jobs.delete(find(id));
        audit.log(actor, "DELETED", "Job", id, "");
    }

    public Job find(Long id) {
        return jobs.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job not found: " + id));
    }

    public JobDto.JobResponse toDto(Job j) {
        return new JobDto.JobResponse(j.getId(), j.getCompany(), j.getTitle(), j.getLocation(),
                j.getExperience(), j.getSalaryMinLpa(), j.getSalaryMaxLpa(), j.getSkillsRequired(),
                j.getDeadline(), j.getSourceLink(), j.getDescription(), j.getPostedBy());
    }

    private String emptyToNull(String v) { return v == null || v.isBlank() ? null : v; }
}

