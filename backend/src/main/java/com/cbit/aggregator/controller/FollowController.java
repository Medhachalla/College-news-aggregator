package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import com.cbit.aggregator.service.FollowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/follow")
public class FollowController {

    private final FollowService followService;
    private final UserRepository userRepo;

    public FollowController(FollowService followService, UserRepository userRepo) {
        this.followService = followService;
        this.userRepo = userRepo;
    }

    /**
     * Toggle follow/unfollow.
     * Body: { "ownerType": "ALUMNI"|"CLUB", "ownerId": "<app-level id>" }
     * Query param: testUserId for dev testing without authentication (optional).
     * If user is authenticated (Principal) we resolve their user id by email.
     * Returns: { "following": true|false }
     */
    @PostMapping("")
    public ResponseEntity<?> toggleFollow(@RequestBody Map<String, String> body,
                                          @RequestParam(value = "testUserId", required = false) String testUserId,
                                          Principal principal) {
        String ownerType = body.get("ownerType");
        String ownerId = body.get("ownerId");

        if (ownerType == null || ownerId == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "ownerType and ownerId required"));
        }

        // resolve acting user id
        String followerMongoId = null;
        if (principal != null && principal.getName() != null) {
            String email = principal.getName();
            Optional<User> opt = userRepo.findByEmail(email);
            if (opt.isPresent()) followerMongoId = opt.get().getId();
        }
        if (followerMongoId == null && testUserId != null && !testUserId.isBlank()) {
            followerMongoId = testUserId;
        }

        if (followerMongoId == null) {
            return ResponseEntity.status(401).body(Map.of("error", "User not authenticated"));
        }

        try {
            boolean following = followService.toggleFollow(followerMongoId, ownerType, ownerId);
            return ResponseEntity.ok(Map.of("following", following));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * GET /api/follow/list
     * Query param: testUserId or authenticated principal.
     * Returns { clubs: [..], alumni: [..] }
     */
    @GetMapping("/list")
    public ResponseEntity<?> listFollowed(@RequestParam(value = "testUserId", required = false) String testUserId,
                                          Principal principal) {
        String followerMongoId = null;

        if (principal != null && principal.getName() != null) {
            Optional<User> opt = userRepo.findByEmail(principal.getName());
            if (opt.isPresent()) followerMongoId = opt.get().getId();
        }
        if (followerMongoId == null && testUserId != null && !testUserId.isBlank()) {
            followerMongoId = testUserId;
        }

        if (followerMongoId == null) {
            return ResponseEntity.status(401).body(Map.of("error", "User not authenticated"));
        }

        try {
            Map<String, Object> result = followService.getFollowedProfiles(followerMongoId);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}