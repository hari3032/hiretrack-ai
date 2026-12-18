package com.hari.hiretrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     private String actorEmail;
     private String action;
     private String entityType;
     private Long entityId;
    @Column(length = 1000) private String details;
     private LocalDateTime createdAt;
    public AuditLog() {}
    public AuditLog(String actorEmail, String action, String entityType, Long entityId, String details) { this.actorEmail=actorEmail; this.action=action; this.entityType=entityType; this.entityId=entityId; this.details=details; this.createdAt=LocalDateTime.now(); }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getActorEmail() { return actorEmail; } public void setActorEmail(String v) { actorEmail = v; }
    public String getAction() { return action; } public void setAction(String v) { action = v; }
    public String getEntityType() { return entityType; } public void setEntityType(String v) { entityType = v; }
    public Long getEntityId() { return entityId; } public void setEntityId(Long v) { entityId = v; }
    public String getDetails() { return details; } public void setDetails(String v) { details = v; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime v) { createdAt = v; }
}

