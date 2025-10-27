package com.cbit.aggregator.service;

import com.cbit.aggregator.model.User;
import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.model.AlumniProfile;
import com.cbit.aggregator.repository.UserRepository;
import com.cbit.aggregator.repository.ClubRepository;
import com.cbit.aggregator.repository.AlumniRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FollowService {

    private final UserRepository userRepo;
    private final ClubRepository clubRepo;
    private final AlumniRepository alumniRepo;

    public FollowService(UserRepository userRepo, ClubRepository clubRepo, AlumniRepository alumniRepo) {
        this.userRepo = userRepo;
        this.clubRepo = clubRepo;
        this.alumniRepo = alumniRepo;
    }

    /**
     * Toggle follow status for followerMongoId on owner (ownerType + ownerAppId).
     * Returns the new following state (true = now following, false = unfollowed).
     */
    public boolean toggleFollow(String followerMongoId, String ownerType, String ownerAppId) {
        if (followerMongoId == null || ownerType == null || ownerAppId == null) {
            throw new IllegalArgumentException("missing follower or owner information");
        }

        Optional<User> opt = userRepo.findById(followerMongoId);
        if (opt.isEmpty()) throw new IllegalArgumentException("follower user not found: " + followerMongoId);

        User user = opt.get();
        String t = ownerType.trim().toUpperCase();

        if ("CLUB".equals(t)) {
            Set<String> set = user.getFollowedClubIds();
            if (set == null) {
                set = new HashSet<>();
                user.setFollowedClubIds(set);
            }
            boolean nowFollowing;
            if (set.contains(ownerAppId)) {
                set.remove(ownerAppId);
                nowFollowing = false;
            } else {
                set.add(ownerAppId);
                nowFollowing = true;
            }
            userRepo.save(user);
            return nowFollowing;
        } else if ("ALUMNI".equals(t) || "ALUM".equals(t)) {
            Set<String> set = user.getFollowedAlumniIds();
            if (set == null) {
                set = new HashSet<>();
                user.setFollowedAlumniIds(set);
            }
            boolean nowFollowing;
            if (set.contains(ownerAppId)) {
                set.remove(ownerAppId);
                nowFollowing = false;
            } else {
                set.add(ownerAppId);
                nowFollowing = true;
            }
            userRepo.save(user);
            return nowFollowing;
        } else {
            throw new IllegalArgumentException("unknown ownerType: " + ownerType);
        }
    }

    /**
     * Return the followed clubs and alumni objects for a follower.
     * Result map contains "clubs" -> List<Club>, "alumni" -> List<AlumniProfile>
     */
    public Map<String, Object> getFollowedProfiles(String followerMongoId) {
        Map<String, Object> out = new HashMap<>();
        if (followerMongoId == null) {
            out.put("clubs", Collections.emptyList());
            out.put("alumni", Collections.emptyList());
            return out;
        }

        Optional<User> opt = userRepo.findById(followerMongoId);
        if (opt.isEmpty()) {
            out.put("clubs", Collections.emptyList());
            out.put("alumni", Collections.emptyList());
            return out;
        }

        User user = opt.get();

        Set<String> clubIds = user.getFollowedClubIds();
        Set<String> alumniIds = user.getFollowedAlumniIds();

        List<Club> clubs = Collections.emptyList();
        List<AlumniProfile> alumni = Collections.emptyList();

        if (clubIds != null && !clubIds.isEmpty()) {
            // repository supports findAllById(Collection<String>)
            Iterable<Club> foundClubs = clubRepo.findAllById(clubIds);
            clubs = new ArrayList<>();
            foundClubs.forEach(clubs::add);
        }

        if (alumniIds != null && !alumniIds.isEmpty()) {
            Iterable<AlumniProfile> foundAlumni = alumniRepo.findAllById(alumniIds);
            alumni = new ArrayList<>();
            foundAlumni.forEach(alumni::add);
        }

        out.put("clubs", clubs);
        out.put("alumni", alumni);
        return out;
    }
}