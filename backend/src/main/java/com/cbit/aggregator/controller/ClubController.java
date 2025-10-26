package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.ClubRepository;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    private final ClubRepository clubRepo;
    private final PostRepository postRepo;

    public ClubController(ClubRepository clubRepo, PostRepository postRepo) {
        this.clubRepo = clubRepo;
        this.postRepo = postRepo;
    }

    // List all clubs
    @GetMapping
    public ResponseEntity<List<Club>> listClubs() {
        return ResponseEntity.ok(clubRepo.findAll());
    }

    // Get single club by id (accepts either repository id or the custom 'id' field)
    @GetMapping("/{id}")
    public ResponseEntity<?> getClub(@PathVariable String id) {
        Optional<Club> found = clubRepo.findById(id);
        if (found.isPresent()) return ResponseEntity.ok(found.get());

        // fallback: search by club.getId() (if your model stores public id in a field named 'id')
        Optional<Club> byField = clubRepo.findAll().stream()
                .filter(c -> c.getId() != null && c.getId().equals(id))
                .findFirst();

        return byField.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get posts for a club (ownerType = "club", ownerId = id)
    @GetMapping("/{id}/posts")
    public ResponseEntity<List<Post>> getClubPosts(@PathVariable String id) {
        List<Post> posts = postRepo.findAll().stream()
                .filter(p -> p.getOwnerType() != null && p.getOwnerType().equalsIgnoreCase("club")
                        && p.getOwnerId() != null && p.getOwnerId().equals(id))
                .collect(Collectors.toList());
        return ResponseEntity.ok(posts);
    }
}