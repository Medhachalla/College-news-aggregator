package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import com.cbit.aggregator.service.PostService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * PostController - exposes CRUD + flexible search endpoints for posts.
 *
 * Endpoints:
 *  GET  /api/posts                      -> flexible search (ownerType, ownerId, tags, q, from, to, page, size, sort)
 *  GET  /api/posts/{id}                 -> get single post
 *  POST /api/posts                      -> create post
 *  DELETE /api/posts/{id}               -> delete post
 *
 *  GET  /api/posts/owner/{ownerId}              -> list posts for ownerId (fallback)
 *  GET  /api/posts/owner/{ownerType}/{ownerId}  -> list (paginated) posts for owner type+id
 */
@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostRepository postRepository;
    private final PostService postService; // service that performs flexible search using MongoTemplate

    public PostController(PostRepository postRepository, PostService postService) {
        this.postRepository = postRepository;
        this.postService = postService;
    }

    /**
     * Flexible listing endpoint.
     *
     * Query params:
     *  - ownerType (optional)
     *  - ownerId   (optional)
     *  - tags      (optional, comma-separated)
     *  - q         (optional search text)
     *  - from      (optional ISO Instant)
     *  - to        (optional ISO Instant)
     *  - page      (default 0)
     *  - size      (default 20)
     *  - sort      (default "createdAt,desc") format field,direction
     *
     * Examples:
     *  /api/posts
     *  /api/posts?ownerType=CLUB&ownerId=CLUB_foo
     *  /api/posts?tags=EVENT,ANNOUNCEMENT&q=hackathon
     */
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
        // parse sort param
        String[] sp = sortParam.split(",");
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        if (sp.length >= 1) {
            Sort.Direction dir = (sp.length > 1 && "asc".equalsIgnoreCase(sp[1])) ? Sort.Direction.ASC : Sort.Direction.DESC;
            sort = Sort.by(dir, sp[0]);
        }

        // Delegate to PostService which constructs the Mongo query
        Page<Post> resultPage = postService.searchPosts(
                ownerType,
                ownerId,
                tagsCsv,
                q,
                fromIso,
                toIso,
                Math.max(0, page),
                Math.max(1, size),
                sort
        );

        return ResponseEntity.ok(resultPage.getContent());
    }

    /**
     * Convenience: return posts for given ownerId (non-paginated). Useful as a simple fallback.
     * e.g. GET /api/posts/owner/ALUM_2019_0002
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Post>> getPostsByOwnerId(@PathVariable String ownerId) {
        List<Post> list = postRepository.findByOwnerId(ownerId);
        return ResponseEntity.ok(list);
    }

    /**
     * Convenience: return posts for ownerType + ownerId (paginated first 100 results).
     * e.g. GET /api/posts/owner/CLUB/CLUB_foo
     */
    @GetMapping("/owner/{ownerType}/{ownerId}")
    public ResponseEntity<List<Post>> getPostsByOwnerTypeAndOwnerId(
            @PathVariable String ownerType,
            @PathVariable String ownerId,
            @RequestParam(value = "size", required = false, defaultValue = "100") int size
    ) {
        // This uses the repository method that returns a Page — request a single big page sorted by createdAt desc
        Page<Post> p = postRepository.findByOwnerTypeIgnoreCaseAndOwnerId(ownerType, ownerId,
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, size), Sort.by(Sort.Direction.DESC, "createdAt"))
        );
        return ResponseEntity.ok(p.getContent());
    }

    /**
     * Get single post by id
     */
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPost(@PathVariable String id) {
        Optional<Post> opt = postRepository.findById(id);
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Create post
     */
    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        if (post.getCreatedAt() == null) {
            post.setCreatedAt(Instant.now());
        }
        Post saved = postRepository.save(post);
        return ResponseEntity.ok(saved);
    }

    /**
     * Delete post
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable String id) {
        if (!postRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        postRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}