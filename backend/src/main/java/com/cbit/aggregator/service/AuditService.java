package com.cbit.aggregator.service;

import com.cbit.aggregator.model.AuditLog;
import com.cbit.aggregator.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    private final AuditLogRepository repo;
    public AuditService(AuditLogRepository repo){ this.repo = repo; }
    public void log(String action, String userId, String details){
        AuditLog a = new AuditLog();
        a.setAction(action);
        a.setUserId(userId);
        a.setDetails(details);
        repo.save(a);
    }
}

