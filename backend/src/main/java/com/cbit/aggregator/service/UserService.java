package com.cbit.aggregator.service;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.model.Role;
import com.cbit.aggregator.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserService {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository userRepo, PasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    public User register(String email, String name, String rawPassword) {
        if (userRepo.findByEmail(email).isPresent()) throw new IllegalArgumentException("email exists");
        User u = new User();
        u.setEmail(email);
        u.setName(name);
        u.setPasswordHash(encoder.encode(rawPassword));
        u.setRoles(Set.of(Role.USER));
        return userRepo.save(u);
    }

    public Optional<User> findByEmail(String email){
        return userRepo.findByEmail(email);
    }

    public User save(User u){ return userRepo.save(u); }
}

