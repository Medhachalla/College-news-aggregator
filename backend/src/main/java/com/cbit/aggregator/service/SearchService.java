package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.model.Club;
import com.cbit.aggregator.model.AlumniProfile;
import com.cbit.aggregator.repository.PostRepository;
import com.cbit.aggregator.repository.ClubRepository;
import com.cbit.aggregator.repository.AlumniRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Search functionality for posts, news, and articles using keywords
 */
@Service
public class SearchService {
    
    private final PostRepository postRepo;
    private final ClubRepository clubRepo;
    private final AlumniRepository alumniRepo;
    
    public SearchService(PostRepository postRepo, ClubRepository clubRepo, AlumniRepository alumniRepo) {
        this.postRepo = postRepo;
        this.clubRepo = clubRepo;
        this.alumniRepo = alumniRepo;
    }
    
    /**
     * Search posts by keywords in title, body, or tags
     */
    public List<Post> searchPosts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }
        
        String searchTerm = keyword.toLowerCase().trim();
        return postRepo.findAll().stream()
            .filter(post -> 
                (post.getTitle() != null && post.getTitle().toLowerCase().contains(searchTerm)) ||
                (post.getBody() != null && post.getBody().toLowerCase().contains(searchTerm)) ||
                (post.getTags() != null && post.getTags().stream()
                    .anyMatch(tag -> tag.toLowerCase().contains(searchTerm)))
            )
            .collect(Collectors.toList());
    }
    
    /**
     * Search clubs by name, description, or categories
     */
    public List<Club> searchClubs(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }
        
        String searchTerm = keyword.toLowerCase().trim();
        return clubRepo.findAll().stream()
            .filter(club -> 
                (club.getName() != null && club.getName().toLowerCase().contains(searchTerm)) ||
                (club.getDescription() != null && club.getDescription().toLowerCase().contains(searchTerm)) ||
                (club.getCategories() != null && club.getCategories().stream()
                    .anyMatch(category -> category.toLowerCase().contains(searchTerm)))
            )
            .collect(Collectors.toList());
    }
    
    /**
     * Search alumni by name, company, domains, or bio
     */
    public List<AlumniProfile> searchAlumni(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }
        
        String searchTerm = keyword.toLowerCase().trim();
        return alumniRepo.findAll().stream()
            .filter(alumni -> 
                (alumni.getName() != null && alumni.getName().toLowerCase().contains(searchTerm)) ||
                (alumni.getCompany() != null && alumni.getCompany().toLowerCase().contains(searchTerm)) ||
                (alumni.getDomains() != null && alumni.getDomains().toLowerCase().contains(searchTerm)) ||
                (alumni.getBio() != null && alumni.getBio().toLowerCase().contains(searchTerm))
            )
            .collect(Collectors.toList());
    }
    
    /**
     * Global search across all content types
     */
    public SearchResults globalSearch(String keyword) {
        return new SearchResults(
            searchPosts(keyword),
            searchClubs(keyword),
            searchAlumni(keyword)
        );
    }
    
    /**
     * Search results container
     */
    public static class SearchResults {
        private final List<Post> posts;
        private final List<Club> clubs;
        private final List<AlumniProfile> alumni;
        
        public SearchResults(List<Post> posts, List<Club> clubs, List<AlumniProfile> alumni) {
            this.posts = posts;
            this.clubs = clubs;
            this.alumni = alumni;
        }
        
        public List<Post> getPosts() { return posts; }
        public List<Club> getClubs() { return clubs; }
        public List<AlumniProfile> getAlumni() { return alumni; }
    }
}
