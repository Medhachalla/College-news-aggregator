package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import com.cbit.aggregator.service.ClubService;
import com.cbit.aggregator.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {
    private final ClubService clubService;
    private final UserRepository userRepo;
    private final AuditService audit;

    public ClubController(ClubService clubService, UserRepository userRepo, AuditService audit){
        this.clubService = clubService; this.userRepo = userRepo; this.audit = audit;
    }

    @GetMapping
    public ResponseEntity<List<Club>> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search
    ){ 
        List<Club> clubs = clubService.list();
        
        // Filter by category if provided
        if (category != null && !category.trim().isEmpty()) {
            clubs = clubs.stream()
                .filter(club -> club.getCategories() != null && 
                    club.getCategories().stream()
                        .anyMatch(cat -> cat.toLowerCase().contains(category.toLowerCase())))
                .collect(java.util.stream.Collectors.toList());
        }
        
        // Filter by search term if provided
        if (search != null && !search.trim().isEmpty()) {
            String searchTerm = search.toLowerCase();
            clubs = clubs.stream()
                .filter(club -> 
                    (club.getName() != null && club.getName().toLowerCase().contains(searchTerm)) ||
                    (club.getDescription() != null && club.getDescription().toLowerCase().contains(searchTerm))
                )
                .collect(java.util.stream.Collectors.toList());
        }
        
        return ResponseEntity.ok(clubs); 
    }

    @GetMapping("/{id}")
    public ResponseEntity<Club> get(@PathVariable String id){
        return ResponseEntity.of(clubService.find(id));
    }

    @PostMapping("/{id}/follow")
    public ResponseEntity<?> follow(@PathVariable String id, Principal principal){
        User u = userRepo.findByEmail(principal.getName()).orElseThrow();
        u.getFollowedClubIds().add(id);
        userRepo.save(u);
        audit.log("follow-club", u.getId(), "followed " + id);
        return ResponseEntity.ok(Map.of("ok", true));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Club c, Principal principal){
        // Ideally restricted to ADMIN; for starter allow and audit
        var saved = clubService.create(c);
        audit.log("create-club", principal.getName(), "created " + saved.getId());
        return ResponseEntity.ok(Map.of("ok", true, "id", saved.getId()));
    }
}
