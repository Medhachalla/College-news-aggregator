package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PostRepository extends MongoRepository<Post, String> {

    List<Post> findByOwnerType(String ownerType);
    List<Post> findByOwnerId(String ownerId);

    List<Post> findByOwnerTypeAndOwnerId(String ownerType, String ownerId);
}
