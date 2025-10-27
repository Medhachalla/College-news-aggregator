package com.cbit.aggregator.controller;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }
    /**
     * GET /api/users
     * returns all users (careful: for production you usually restrict or paginate this)
     */
    @GetMapping
    public ResponseEntity<List<User>> listUsers() {
        List<User> list = userRepo.findAll();
        return ResponseEntity.ok(list);
    }

    /**
     * GET /api/users/{id}
     * Accepts either:
     *  - the Mongo _id (ObjectId string) OR
     *  - the app-level id (eg. "ALUM_2019_0002" or "CLUB_foo_1") — repository must provide findByAppId(...)
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable("id") String id) {
        // try find by Mongo _id first
        Optional<User> byMongoId = userRepo.findById(id);
        if (byMongoId.isPresent()) return ResponseEntity.ok(byMongoId.get());




        // optional: try by email as last resort
        Optional<User> byEmail = userRepo.findByEmail(id);
        if (byEmail.isPresent()) return ResponseEntity.ok(byEmail.get());

        return ResponseEntity.notFound().build();
    }

    // ✅ Follow a Club
    @PostMapping("/follow/club/{clubId}")
    public ResponseEntity<?> followClub(Principal principal, @PathVariable String clubId) {
        if (principal == null) return ResponseEntity.status(401).build();

        var userOpt = userRepo.findByEmail(principal.getName());
        if (userOpt.isEmpty()) return ResponseEntity.notFound().build();

        User user = userOpt.get();
        Set<String> followedClubs = user.getFollowedClubIds();
        if (followedClubs == null) followedClubs = new HashSet<>();
        followedClubs.add(clubId);
        user.setFollowedClubIds(followedClubs);
        userRepo.save(user);

        return ResponseEntity.ok("Followed club: " + clubId);
    }

    // ✅ Unfollow a Club
    @PostMapping("/unfollow/club/{clubId}")
    public ResponseEntity<?> unfollowClub(Principal principal, @PathVariable String clubId) {
        if (principal == null) return ResponseEntity.status(401).build();

        var userOpt = userRepo.findByEmail(principal.getName());
        if (userOpt.isEmpty()) return ResponseEntity.notFound().build();

        User user = userOpt.get();
        Set<String> followedClubs = user.getFollowedClubIds();
        if (followedClubs != null) {
            followedClubs.remove(clubId);
            user.setFollowedClubIds(followedClubs);
            userRepo.save(user);
        }

        return ResponseEntity.ok("Unfollowed club: " + clubId);
    }

    // ✅ Follow an Alumni
    @PostMapping("/follow/alumni/{alumniId}")
    public ResponseEntity<?> followAlumni(Principal principal, @PathVariable String alumniId) {
        if (principal == null) return ResponseEntity.status(401).build();

        var userOpt = userRepo.findByEmail(principal.getName());
        if (userOpt.isEmpty()) return ResponseEntity.notFound().build();

        User user = userOpt.get();
        Set<String> followedAlumni = user.getFollowedAlumniIds();
        if (followedAlumni == null) followedAlumni = new HashSet<>();
        followedAlumni.add(alumniId);
        user.setFollowedAlumniIds(followedAlumni);
        userRepo.save(user);

        return ResponseEntity.ok("Followed alumni: " + alumniId);
    }

    // ✅ Unfollow an Alumni
    @PostMapping("/unfollow/alumni/{alumniId}")
    public ResponseEntity<?> unfollowAlumni(Principal principal, @PathVariable String alumniId) {
        if (principal == null) return ResponseEntity.status(401).build();

        var userOpt = userRepo.findByEmail(principal.getName());
        if (userOpt.isEmpty()) return ResponseEntity.notFound().build();

        User user = userOpt.get();
        Set<String> followedAlumni = user.getFollowedAlumniIds();
        if (followedAlumni != null) {
            followedAlumni.remove(alumniId);
            user.setFollowedAlumniIds(followedAlumni);
            userRepo.save(user);
        }

        return ResponseEntity.ok("Unfollowed alumni: " + alumniId);
    }
}