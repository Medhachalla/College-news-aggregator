package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.AlumniProfile;
import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.AlumniRepository;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alumni")
public class AlumniController {

    private final AlumniRepository alumniRepo;
    private final PostRepository postRepo;

    public AlumniController(AlumniRepository alumniRepo, PostRepository postRepo) {
        this.alumniRepo = alumniRepo;
        this.postRepo = postRepo;
    }

    // List all alumni
    @GetMapping
    public ResponseEntity<List<AlumniProfile>> listAlumni() {
        return ResponseEntity.ok(alumniRepo.findAll());
    }

    // Get single alumni profile by id (repo id or public id field)
    @GetMapping("/{id}")
    public ResponseEntity<?> getAlumni(@PathVariable String id) {
        Optional<AlumniProfile> found = alumniRepo.findById(id);
        if (found.isPresent()) return ResponseEntity.ok(found.get());

        Optional<AlumniProfile> byField = alumniRepo.findAll().stream()
                .filter(a -> a.getId() != null && a.getId().equals(id))
                .findFirst();

        return byField.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get posts for an alumni (ownerType = "alumni", ownerId = id)
    @GetMapping("/{id}/posts")
    public ResponseEntity<List<Post>> getAlumniPosts(@PathVariable String id) {
        List<Post> posts = postRepo.findAll().stream()
                .filter(p -> p.getOwnerType() != null && p.getOwnerType().equalsIgnoreCase("alumni")
                        && p.getOwnerId() != null && p.getOwnerId().equals(id))
                .collect(Collectors.toList());
        return ResponseEntity.ok(posts);
    }
}