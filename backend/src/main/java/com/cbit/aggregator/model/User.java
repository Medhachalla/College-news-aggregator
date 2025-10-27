package com.cbit.aggregator.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Document("users")
public class User {
    @Id
    private String id;
    private String name;
    private String email;
    private String password;
    private Set<String> roles = new HashSet<>();
    private Set<String> followedClubIds= new HashSet<>();
    private Set<String> followedAlumniIds= new HashSet<>();

    public User() {
        this.roles.add("USER");
    }

    public User(String id,String name, String email, String password, Set<String> roles) {
        this.id=id;
        this.name = name;
        this.email = email;
        this.password = password;
        if(roles == null || roles.isEmpty()){
            this.roles.add("USER");
        }
        else{
            this.roles = roles;
        }


    }


    // getters / setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles){
        this.roles= (roles== null)? new HashSet<>() : roles;
        if (this.roles.isEmpty()) this.roles.add("USER");
    }

    // for convinience
    public void addRole(String role) {
        if (role != null) this.roles.add(role);
    }

    public void removeRole(String role) {
        if (role != null) this.roles.remove(role);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(getId(), user.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }


    public Set<String> getFollowedClubIds() {
        return followedClubIds;
    }

    public void setFollowedClubIds(Set<String> followedClubIds) {
        this.followedClubIds = followedClubIds;
    }

    public Set<String> getFollowedAlumniIds() {
        return followedAlumniIds;
    }

    public void setFollowedAlumniIds(Set<String> followedAlumniIds) {
        this.followedAlumniIds = followedAlumniIds;
    }
    


}
    
    
