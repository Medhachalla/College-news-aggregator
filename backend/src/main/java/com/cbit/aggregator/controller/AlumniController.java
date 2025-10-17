package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.AlumniProfile;
import com.cbit.aggregator.repository.AlumniRepository;
import com.cbit.aggregator.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/alumni")
public class AlumniController {
    private final AlumniRepository repo;
    private final AuditService audit;

    public AlumniController(AlumniRepository repo, AuditService audit) { this.repo = repo; this.audit = audit; }

    @GetMapping
    public ResponseEntity<List<AlumniProfile>> list() { return ResponseEntity.ok(repo.findAll()); }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody AlumniProfile a, Principal principal){
        var saved = repo.save(a);
        audit.log("create-alumni", principal != null ? principal.getName() : "anon", "created " + saved.getId());
        return ResponseEntity.ok(Map.of("ok", true, "id", saved.getId()));
    }
}

