package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class JobApplication {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull private Long jobId;
    @NotBlank private String candidateEmail;
    @Enumerated(EnumType.STRING) @NotNull private Stage stage;
     private LocalDate appliedDate;
     private LocalDate followUpDate;
    @Column(length = 2000) private String notes;
     private Integer matchScore;
     private LocalDateTime createdAt;
     private LocalDateTime updatedAt;
    public JobApplication() {}
    public JobApplication(Long jobId, String candidateEmail, Stage stage, LocalDate appliedDate, LocalDate followUpDate, String notes, Integer matchScore) { this.jobId=jobId; this.candidateEmail=candidateEmail; this.stage=stage; this.appliedDate=appliedDate; this.followUpDate=followUpDate; this.notes=notes; this.matchScore=matchScore; this.createdAt=LocalDateTime.now(); this.updatedAt=LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getJobId() { return jobId; } public void setJobId(Long v) { jobId = v; }
    public String getCandidateEmail() { return candidateEmail; } public void setCandidateEmail(String v) { candidateEmail = v; }
    public Stage getStage() { return stage; } public void setStage(Stage v) { stage = v; }
    public LocalDate getAppliedDate() { return appliedDate; } public void setAppliedDate(LocalDate v) { appliedDate = v; }
    public LocalDate getFollowUpDate() { return followUpDate; } public void setFollowUpDate(LocalDate v) { followUpDate = v; }
    public String getNotes() { return notes; } public void setNotes(String v) { notes = v; }
    public Integer getMatchScore() { return matchScore; } public void setMatchScore(Integer v) { matchScore = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
    public LocalDateTime getUpdatedAt() { return updatedAt; } public void setUpdatedAt(LocalDateTime v) { updatedAt = v; }
}

