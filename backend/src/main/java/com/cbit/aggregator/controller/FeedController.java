package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    private final PostRepository postRepository;

    public FeedController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // Return the latest feed (all posts regardless of owner)
    @GetMapping
    public ResponseEntity<List<Post>> feed() {
        List<Post> posts = postRepository.findAll();
        return ResponseEntity.ok(posts);
    }

    // Optional filter by ownerType (e.g., CLUB or ALUMNI)
    @GetMapping(params = "ownerType")
    public ResponseEntity<List<Post>> feedByOwnerType(@RequestParam String ownerType) {
        List<Post> posts = postRepository.findByOwnerType(ownerType.toUpperCase());
        return ResponseEntity.ok(posts);
    }

    // Optional filter by both ownerType and ownerId
    @GetMapping(params = {"ownerType", "ownerId"})
    public ResponseEntity<List<Post>> feedByOwner(
            @RequestParam String ownerType,
            @RequestParam String ownerId
    ) {
        List<Post> posts = postRepository.findByOwnerTypeAndOwnerId(ownerType.toUpperCase(), ownerId);
        return ResponseEntity.ok(posts);
    }
}