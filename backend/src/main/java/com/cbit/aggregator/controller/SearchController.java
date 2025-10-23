package com.cbit.aggregator.controller;

import com.cbit.aggregator.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller for search functionality
 */
@RestController
@RequestMapping("/api/search")
public class SearchController {
    
    private final SearchService searchService;
    
    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }
    
    @GetMapping("/posts")
    public ResponseEntity<?> searchPosts(@RequestParam String keyword) {
        return ResponseEntity.ok(searchService.searchPosts(keyword));
    }
    
    @GetMapping("/clubs")
    public ResponseEntity<?> searchClubs(@RequestParam String keyword) {
        return ResponseEntity.ok(searchService.searchClubs(keyword));
    }
    
    @GetMapping("/alumni")
    public ResponseEntity<?> searchAlumni(@RequestParam String keyword) {
        return ResponseEntity.ok(searchService.searchAlumni(keyword));
    }
    
    @GetMapping("/global")
    public ResponseEntity<?> globalSearch(@RequestParam String keyword) {
        SearchService.SearchResults results = searchService.globalSearch(keyword);
        return ResponseEntity.ok(Map.of(
            "posts", results.getPosts(),
            "clubs", results.getClubs(),
            "alumni", results.getAlumni()
        ));
    }
}
