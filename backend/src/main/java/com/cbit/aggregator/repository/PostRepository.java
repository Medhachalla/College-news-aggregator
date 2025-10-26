package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PostRepository extends MongoRepository<Post, String> {

    // find posts for an owner (case-insensitive ownerType)
    List<Post> findByOwnerTypeIgnoreCaseAndOwnerId(String ownerType, String ownerId);

    // pageable (recommended)
    Page<Post> findByOwnerTypeIgnoreCaseAndOwnerId(String ownerType, String ownerId, Pageable pageable);

    // convenience: find by ownerId alone
    List<Post> findByOwnerId(String ownerId);

    // feed: all posts sorted by createdAt desc
    Page<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);

    List<Post> findByOwnerTypeAndOwnerId(String ownerType, String ownerId);

}