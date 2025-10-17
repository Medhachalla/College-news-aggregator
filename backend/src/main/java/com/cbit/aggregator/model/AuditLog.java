package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("audit_logs")
public class AuditLog {
    @Id private String id;
    private String action;
    private String userId;
    private String details;
    private Instant createdAt = Instant.now();

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getAction(){ return action; }
    public void setAction(String action){ this.action = action; }
    public String getUserId(){ return userId; }
    public void setUserId(String userId){ this.userId = userId; }
    public String getDetails(){ return details; }
    public void setDetails(String details){ this.details = details; }
    public Instant getCreatedAt(){ return createdAt; }
    public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
}

