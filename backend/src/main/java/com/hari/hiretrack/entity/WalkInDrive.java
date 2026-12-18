package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "walk_in_drives")
public class WalkInDrive {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String company;
    @NotBlank private String role;
     private LocalDate driveDate;
     private String reportingTime;
    @NotBlank private String city;
    @Column(length = 1000) private String venue;
    @Column(length = 1000) private String eligibility;
    @Column(length = 1000) private String documents;
     private String status;
     private LocalDateTime createdAt;
    public WalkInDrive() {}
    public WalkInDrive(String company, String role, LocalDate driveDate, String reportingTime, String city, String venue, String eligibility, String documents, String status) { this.company=company; this.role=role; this.driveDate=driveDate; this.reportingTime=reportingTime; this.city=city; this.venue=venue; this.eligibility=eligibility; this.documents=documents; this.status=status; this.createdAt=LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getCompany() { return company; } public void setCompany(String v) { company = v; }
    public String getRole() { return role; } public void setRole(String v) { role = v; }
    public LocalDate getDriveDate() { return driveDate; } public void setDriveDate(LocalDate v) { driveDate = v; }
    public String getReportingTime() { return reportingTime; } public void setReportingTime(String v) { reportingTime = v; }
    public String getCity() { return city; } public void setCity(String v) { city = v; }
    public String getVenue() { return venue; } public void setVenue(String v) { venue = v; }
    public String getEligibility() { return eligibility; } public void setEligibility(String v) { eligibility = v; }
    public String getDocuments() { return documents; } public void setDocuments(String v) { documents = v; }
    public String getStatus() { return status; } public void setStatus(String v) { status = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
}

