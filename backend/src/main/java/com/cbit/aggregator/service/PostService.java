package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class PostService {
    private final PostRepository postrepo;

    public PostService(PostRepository postrepo) {
        this.postrepo = postrepo;
    }



    public List<Post> getPostsForOwner(String ownerType, String ownerId) {
        if (ownerType == null || ownerId == null) return Collections.emptyList();
        return postrepo.findByOwnerTypeAndOwnerId(ownerType, ownerId);
    }



    public Post savePost(Post p) {
        return postrepo.save(p);
    }
}
