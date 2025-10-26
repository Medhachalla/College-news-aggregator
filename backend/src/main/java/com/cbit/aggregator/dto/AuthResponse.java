package com.cbit.aggregator.dto;

import java.util.Set;

public class AuthResponse {
    private String id;
    private String email;
    private String name;
    private Set<String> roles;

    public AuthResponse() {}

    public AuthResponse(String id, String email, String name, Set<String>roles) {
        this.id = id; this.email = email; this.name = name;
        this.roles=roles;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getName() { return name; }

    public Set<String> getRoles() {
        return roles;
    }
    public void setRoles(Set<String> roles){
        this.roles=roles;
    }
}

