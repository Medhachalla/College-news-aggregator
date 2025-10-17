package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {
    private final PostRepository repo;

    public PostService(PostRepository repo){ this.repo = repo; }

    public Post create(Post p){ return repo.save(p); }

    public List<Post> recent(){ return repo.findTop50ByOrderByCreatedAtDesc(); }

    public List<Post> byClubs(List<String> clubIds){ return repo.findByClubIdInOrderByCreatedAtDesc(clubIds); }

    public List<Post> byTags(List<String> tags){ return repo.findByTagsInOrderByCreatedAtDesc(tags); }
}

