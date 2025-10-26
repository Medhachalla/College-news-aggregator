package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.ClubRepository;
import com.cbit.aggregator.repository.PostRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    private final ClubRepository clubRepository;
    private final PostRepository postRepository;
    private final Logger log = LoggerFactory.getLogger(ClubController.class);

    public ClubController(ClubRepository clubRepository, PostRepository postRepository) {
        this.clubRepository = clubRepository;
        this.postRepository = postRepository;
    }

    // GET /api/clubs
    @GetMapping
    public ResponseEntity<List<Club>> listAll() {
        List<Club> list = clubRepository.findAll();
        return ResponseEntity.ok(list);
    }

    // GET /api/clubs/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Club> getById(@PathVariable String id) {
        Optional<Club> opt = clubRepository.findById(id);
        if (opt.isPresent()) {
            return ResponseEntity.ok(opt.get());
        } else {
            log.debug("Club not found for id={}", id);
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/clubs/{id}/posts
    @GetMapping("/{id}/posts")
    public ResponseEntity<List<Post>> getPostsForClub(@PathVariable String id) {
        List<Post> posts = postRepository.findByOwnerTypeAndOwnerId("CLUB", id);
        return ResponseEntity.ok(posts);
    }
}