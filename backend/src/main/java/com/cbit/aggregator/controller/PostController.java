package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.service.PostService;
import com.cbit.aggregator.service.AuditService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final AuditService audit;

    public PostController(PostService postService, AuditService audit){
        this.postService = postService; this.audit = audit;
    }

    @GetMapping
    public ResponseEntity<List<Post>> listRecent() {
        return ResponseEntity.ok(postService.recent());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Post p, Principal principal){
        p.setAuthorUserId(principal.getName());
        var saved = postService.create(p);
        audit.log("create-post", principal.getName(), "created " + saved.getId());
        return ResponseEntity.ok(Map.of("ok", true, "id", saved.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Post> get(@PathVariable String id){
        return ResponseEntity.of(postService
                                 .recent()
                                 .stream()
                                 .filter(x -> id.equals(x.getId()))
                                 .findFirst());
    }
}

