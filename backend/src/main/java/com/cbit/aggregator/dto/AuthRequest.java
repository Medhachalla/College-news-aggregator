package com.cbit.aggregator.dto;

import java.util.Set;

public class AuthRequest {
    private String email;
    private String password;
    private String name; // optional for register
    private Set<String> roles;

    public AuthRequest() {}

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<String> getRoles() {
        return roles;
    }
    public void setRoles(Set<String> roles){
        this.roles=roles;
    }
}