package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PostRepository extends MongoRepository<Post, String> {
    List<Post> findTop50ByOrderByCreatedAtDesc();
    List<Post> findByClubIdInOrderByCreatedAtDesc(List<String> clubIds);
    List<Post> findByTagsInOrderByCreatedAtDesc(List<String> tags);
}

