package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepo;

    public PostController(PostRepository postRepo) {
        this.postRepo = postRepo;
    }

    /**
     * GET /api/posts
     * Optional query params:
     *  - ownerType (e.g. CLUB or ALUMNI)
     *  - ownerId
     *  - page (default 0)
     *  - size (default 20)
     *
     * Examples:
     *  /api/posts                      -> paginated global feed
     *  /api/posts?ownerType=CLUB&ownerId=CLUB_x -> posts for that club
     */
    @GetMapping
    public ResponseEntity<List<Post>> listPosts(
            @RequestParam(value = "ownerType", required = false) String ownerType,
            @RequestParam(value = "ownerId", required = false) String ownerId,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "20") int size
    ) {
        // pagination + sort: newest first
        PageRequest pageable = PageRequest.of(Math.max(0, page), Math.max(1, size), Sort.by(Sort.Direction.DESC, "createdAt"));

        if (ownerType != null && ownerId != null) {
            Page<Post> p = postRepo.findByOwnerTypeIgnoreCaseAndOwnerId(ownerType, ownerId, pageable);
            return ResponseEntity.ok(p.getContent());
        } else if (ownerId != null) {
            // fallback if caller only provides ownerId
            List<Post> list = postRepo.findByOwnerId(ownerId);
            return ResponseEntity.ok(list);
        } else {
            Page<Post> p = postRepo.findAllByOrderByCreatedAtDesc(pageable);
            return ResponseEntity.ok(p.getContent());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> getPost(@PathVariable String id) {
        return postRepo.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        if (post.getCreatedAt() == null) post.setCreatedAt(Instant.now());
        Post saved = postRepo.save(post);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable String id) {
        if (!postRepo.existsById(id)) return ResponseEntity.notFound().build();
        postRepo.deleteById(id);
        return ResponseEntity.ok().build();
    }
}