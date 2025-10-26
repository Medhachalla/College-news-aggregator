package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PostRepository extends MongoRepository<Post, String> {

    // find paginated posts for ownerType + ownerId
    Page<Post> findByOwnerTypeIgnoreCaseAndOwnerId(String ownerType, String ownerId, Pageable pageable);

    // fallback: find posts by ownerId (non-paginated)
    List<Post> findByOwnerId(String ownerId);

    // find posts that have any of the provided tags (tags are expected to be normalized case)
    Page<Post> findByTagsIn(List<String> tags, Pageable pageable);

    // combined owner + tags
    Page<Post> findByOwnerTypeIgnoreCaseAndOwnerIdAndTagsIn(String ownerType, String ownerId, List<String> tags, Pageable pageable);

    // global feed ordered by createdAt desc (used by some callers)
    Page<Post> findAllByOrderByCreatedAtDesc(Pageable pageable);
}