package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.model.User;
import com.cbit.aggregator.model.Role;
import com.cbit.aggregator.repository.PostRepository;
import com.cbit.aggregator.repository.UserRepository;
import com.cbit.aggregator.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepository;
    private final PostService postService;
    private final UserRepository userRepo;

    public PostController(PostRepository postRepository, PostService postService, UserRepository userRepo) {
        this.postRepository = postRepository;
        this.postService = postService;
        this.userRepo = userRepo;
    }

    @GetMapping
    public ResponseEntity<List<Post>> listPosts(
            @RequestParam(value = "ownerType", required = false) String ownerType,
            @RequestParam(value = "ownerId", required = false) String ownerId,
            @RequestParam(value = "tags", required = false) String tagsCsv,
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "from", required = false) String fromIso,
            @RequestParam(value = "to", required = false) String toIso,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "20") int size,
            @RequestParam(value = "sort", required = false, defaultValue = "createdAt,desc") String sortParam
    ) {
        String[] sp = sortParam.split(",");
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        if (sp.length >= 1) {
            Sort.Direction dir = (sp.length > 1 && "asc".equalsIgnoreCase(sp[1])) ? Sort.Direction.ASC : Sort.Direction.DESC;
            sort = Sort.by(dir, sp[0]);
        }

        Page<Post> resultPage = postService.searchPosts(
                ownerType, ownerId, tagsCsv, q, fromIso, toIso,
                Math.max(0, page), Math.max(1, size), sort
        );

        return ResponseEntity.ok(resultPage.getContent());
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Post>> getPostsByOwnerId(@PathVariable String ownerId) {
        return ResponseEntity.ok(postRepository.findByOwnerId(ownerId));
    }

    @GetMapping("/owner/{ownerType}/{ownerId}")
    public ResponseEntity<List<Post>> getPostsByOwnerTypeAndOwnerId(
            @PathVariable String ownerType,
            @PathVariable String ownerId
    ) {
        Page<Post> p = postRepository.findByOwnerTypeIgnoreCaseAndOwnerId(
                ownerType, ownerId,
                org.springframework.data.domain.PageRequest.of(0, 100, Sort.by(Sort.Direction.DESC, "createdAt"))
        );
        return ResponseEntity.ok(p.getContent());
    }

 @GetMapping("/{id}")
public ResponseEntity<?> getPostById(@PathVariable String id) {
    Optional<Post> post = postRepository.findById(id);
    if (post.isEmpty()) {
        return ResponseEntity.status(404).body("Post not found");
    }
    return ResponseEntity.ok(post.get());
}
    @PostMapping
public ResponseEntity<?> createPost(@RequestBody Post post) {

    // ❗ Validate required fields
    if (post.getOwnerId() == null || post.getOwnerType() == null) {
        return ResponseEntity.status(400).body("ownerId and ownerType required");
    }

    // Set timestamp if missing
    if (post.getCreatedAt() == null) {
        post.setCreatedAt(Instant.now());
    }

    Post saved = postRepository.save(post);
    return ResponseEntity.ok(saved);
}


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable String id) {
        if (!postRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        postRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
