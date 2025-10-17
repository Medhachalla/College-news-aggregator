package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("reset_tokens")
public class ResetToken {
    @Id private String id;
    private String userId;
    private String token;

    @Indexed(name = "expiresAtIndex", expireAfterSeconds = 0)
    private Instant expiresAt;

    // getters/setters
    public String getId(){ return id; }
    public void setId(String id){ this.id = id; }
    public String getUserId(){ return userId; }
    public void setUserId(String userId){ this.userId = userId; }
    public String getToken(){ return token; }
    public void setToken(String token){ this.token = token; }
    public Instant getExpiresAt(){ return expiresAt; }
    public void setExpiresAt(Instant expiresAt){ this.expiresAt = expiresAt; }
}

