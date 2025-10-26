package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepository;
    private final Logger log = LoggerFactory.getLogger(PostController.class);

    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // GET /api/posts
    // optional params: ownerType, ownerId, page, size
    @GetMapping
    public ResponseEntity<List<Post>> listPosts(
            @RequestParam(required = false) String ownerType,
            @RequestParam(required = false) String ownerId,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "50") int size
    ) {
        // if both ownerType and ownerId present -> filter by both
        if (ownerType != null && ownerId != null) {
            List<Post> posts = postRepository.findByOwnerTypeAndOwnerId(ownerType.toUpperCase(), ownerId);
            return ResponseEntity.ok(posts);
        }

        // if only ownerId present -> filter by ownerId
        if (ownerId != null) {
            List<Post> posts = postRepository.findByOwnerId(ownerId);
            return ResponseEntity.ok(posts);
        }

        // if only ownerType present -> filter by ownerType
        if (ownerType != null) {
            List<Post> posts = postRepository.findByOwnerType(ownerType.toUpperCase());
            return ResponseEntity.ok(posts);
        }

        // otherwise return paged / all posts (paged for safety)
        List<Post> posts = postRepository.findAll(PageRequest.of(Math.max(0, page), Math.max(1, size))).getContent();
        return ResponseEntity.ok(posts);
    }

    // GET /api/posts/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Post> getById(@PathVariable String id) {
        return postRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}