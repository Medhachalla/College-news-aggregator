package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Document("users")
public class User {
    @Id private String id;

    @Indexed(unique = true)
    private String email;
    private String name;
    private String passwordHash;
    private Set<Role> roles = new HashSet<>();
    private Set<String> followedClubIds = new HashSet<>();
    private Set<String> interests = new HashSet<>();
    private Instant createdAt = Instant.now();

    // getters / setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }

    public Set<String> getFollowedClubIds() { return followedClubIds; }
    public void setFollowedClubIds(Set<String> followedClubIds) { this.followedClubIds = followedClubIds; }

    public Set<String> getInterests() { return interests; }
    public void setInterests(Set<String> interests) { this.interests = interests; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}

