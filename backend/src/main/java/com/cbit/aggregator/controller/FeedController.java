package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import com.cbit.aggregator.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.*;

@RestController
@RequestMapping("/api/feed")
public class FeedController {
    private final PostService postService;
    private final UserRepository userRepo;

    public FeedController(PostService postService, UserRepository userRepo){
        this.postService = postService; this.userRepo = userRepo;
    }

    @GetMapping
    public ResponseEntity<List<Post>> feed(Principal principal){
        User me = userRepo.findByEmail(principal.getName()).orElse(null);
        if (me == null) return ResponseEntity.ok(List.of());
        var merged = new LinkedHashMap<String, Post>();

        var followed = new ArrayList<>(me.getFollowedClubIds()==null ? List.of() : me.getFollowedClubIds());
        if (!followed.isEmpty()) postService.byClubs(followed).forEach(p -> merged.put(p.getId(), p));

        var interests = new ArrayList<>(me.getInterests()==null ? List.of() : me.getInterests());
        if (!interests.isEmpty()) postService.byTags(interests).forEach(p -> merged.put(p.getId(), p));

        if (merged.isEmpty()) postService.recent().forEach(p -> merged.put(p.getId(), p));
        return ResponseEntity.ok(new ArrayList<>(merged.values()));
    }
}

