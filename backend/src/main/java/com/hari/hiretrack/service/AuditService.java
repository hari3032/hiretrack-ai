package com.hari.hiretrack.service;

import com.hari.hiretrack.entity.AuditLog;
import com.hari.hiretrack.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Writes an audit trail entry for important actions (stage changes, logins, CRUD). */
@Service
public class AuditService {
    private final AuditLogRepository repository;

    public AuditService(AuditLogRepository repository) { this.repository = repository; }

    public void log(String actorEmail, String action, String entityType, Long entityId, String details) {
        repository.save(new AuditLog(actorEmail, action, entityType, entityId, details));
    }

    public List<String> recentActivity() {
        return repository.findTop20ByOrderByCreatedAtDesc().stream()
                .map(a -> a.getCreatedAt() + " - " + a.getActorEmail() + " " + a.getAction()
                        + " " + a.getEntityType() + (a.getDetails() == null ? "" : ": " + a.getDetails()))
                .toList();
    }
}

