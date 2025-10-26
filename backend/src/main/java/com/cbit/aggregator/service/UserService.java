package com.cbit.aggregator.service;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Register a new user.
     * @param email plain email (will be lowercased)
     * @param plainPassword plain password (will be BCrypt hashed)
     * @param name display name
     * @param roles optional set of roles (e.g. {"ADMIN","USER"}). If null/empty, defaults to {"USER"}.
     * @return the saved User
     * @throws IllegalArgumentException if email already exists or input invalid
     */
    public User register(String email, String plainPassword, String name, Set<String> roles) {
        if (email == null || email.isBlank() || plainPassword == null || plainPassword.isBlank()) {
            throw new IllegalArgumentException("email & password required");
        }

        String e = email.toLowerCase().trim();
        if (userRepo.existsByEmail(e)) {
            throw new IllegalArgumentException("email already registered");
        }

        Set<String> safeRoles = (roles == null || roles.isEmpty()) ? new HashSet<>() : new HashSet<>(roles);
        // ensure default role USER exists
        if (safeRoles.isEmpty()) safeRoles.add("USER");

        // hash password
        String hashed = passwordEncoder.encode(plainPassword);

        User u = new User();
        u.setEmail(e);
        u.setName(name);
        u.setPassword(hashed);
        u.setRoles(safeRoles);

        return userRepo.save(u);
    }

    // convenience helpers used by controllers
    public User findByEmail(String email) {
        return userRepo.findByEmail(email).orElse(null);
    }
}