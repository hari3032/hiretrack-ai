package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "jobs")
public class Job {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String company;
    @NotBlank private String title;
    @NotBlank private String location;
     private String experience;
     private Double salaryMinLpa;
     private Double salaryMaxLpa;
    @Column(length = 1000) private String skillsRequired;
     private LocalDate deadline;
    @Column(length = 500) private String sourceLink;
    @Column(length = 2000) private String description;
     private String postedBy;
     private LocalDateTime createdAt;
    public Job() {}
    public Job(String company, String title, String location, String experience, Double salaryMinLpa, Double salaryMaxLpa, String skillsRequired, LocalDate deadline, String sourceLink, String description, String postedBy) { this.company=company; this.title=title; this.location=location; this.experience=experience; this.salaryMinLpa=salaryMinLpa; this.salaryMaxLpa=salaryMaxLpa; this.skillsRequired=skillsRequired; this.deadline=deadline; this.sourceLink=sourceLink; this.description=description; this.postedBy=postedBy; this.createdAt=LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCompany() { return company; } public void setCompany(String v) { company = v; }
    public String getTitle() { return title; } public void setTitle(String v) { title = v; }
    public String getLocation() { return location; } public void setLocation(String v) { location = v; }
    public String getExperience() { return experience; } public void setExperience(String v) { experience = v; }
    public Double getSalaryMinLpa() { return salaryMinLpa; } public void setSalaryMinLpa(Double v) { salaryMinLpa = v; }
    public Double getSalaryMaxLpa() { return salaryMaxLpa; } public void setSalaryMaxLpa(Double v) { salaryMaxLpa = v; }
    public String getSkillsRequired() { return skillsRequired; } public void setSkillsRequired(String v) { skillsRequired = v; }
    public LocalDate getDeadline() { return deadline; } public void setDeadline(LocalDate v) { deadline = v; }
    public String getSourceLink() { return sourceLink; } public void setSourceLink(String v) { sourceLink = v; }
    public String getDescription() { return description; } public void setDescription(String v) { description = v; }
    public String getPostedBy() { return postedBy; } public void setPostedBy(String v) { postedBy = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
}

