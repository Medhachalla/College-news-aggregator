package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.AlumniProfile;
import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.AlumniRepository;
import com.cbit.aggregator.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/alumni")
public class AlumniController {

    private final AlumniRepository alumniRepository;
    private final PostRepository postRepository;
    private final Logger log = LoggerFactory.getLogger(AlumniController.class);

    public AlumniController(AlumniRepository alumniRepository, PostRepository postRepository) {
        this.alumniRepository = alumniRepository;
        this.postRepository = postRepository;
    }

    // GET /api/alumni
    @GetMapping
    public ResponseEntity<List<AlumniProfile>> listAll() {
        List<AlumniProfile> list = alumniRepository.findAll();
        return ResponseEntity.ok(list);
    }

    // GET /api/alumni/{id}
    @GetMapping("/{id}")
    public ResponseEntity<AlumniProfile> getById(@PathVariable String id) {
        Optional<AlumniProfile> opt = alumniRepository.findById(id);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        } else {
            log.debug("Alumni not found for id={}", id);
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/alumni/{id}/posts
    @GetMapping("/{id}/posts")
    public ResponseEntity<List<Post>> getPostsForAlumni(@PathVariable String id) {
        // ownerType in posts is expected to be "ALUMNI"
        List<Post> posts = postRepository.findByOwnerTypeAndOwnerId("ALUMNI", id);
        return ResponseEntity.ok(posts);
    }
}