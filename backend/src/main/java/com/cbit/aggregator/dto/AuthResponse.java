package com.cbit.aggregator.dto;

import java.util.Set;

public class AuthResponse {
    private String id;
    private String email;
    private String name;
    private Set<String> roles;
    private String ownerId;
    private String ownerType;

    public AuthResponse(
            String id,
            String email,
            String name,
            Set<String> roles,
            String ownerId,
            String ownerType
    ) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.roles = roles;
        this.ownerId = ownerId;
        this.ownerType = ownerType;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public Set<String> getRoles() { return roles; }
    public String getOwnerId() { return ownerId; }
    public String getOwnerType() { return ownerType; }

    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
    public void setOwnerType(String ownerType) { this.ownerType = ownerType; }
}

