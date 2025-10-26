package com.cbit.aggregator.service;

import com.cbit.aggregator.model.Post;
import com.cbit.aggregator.repository.PostRepository;
import org.springframework.data.domain.*;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final MongoTemplate mongo;

    public PostService(PostRepository postRepository, MongoTemplate mongo) {
        this.postRepository = postRepository;
        this.mongo = mongo;
    }

    public Page<Post> searchPosts(
            String ownerType,
            String ownerId,
            String tagsCsv,
            String q,
            String fromIso,
            String toIso,
            int page,
            int size,
            Sort sort
    ) {
        // If the combination is simple, you can call repository methods; for full flexibility use MongoTemplate query:
        Query query = new Query();

        if (ownerType != null && !ownerType.isBlank()) {
            query.addCriteria(Criteria.where("ownerType").is(ownerType));
        }
        if (ownerId != null && !ownerId.isBlank()) {
            query.addCriteria(Criteria.where("ownerId").is(ownerId));
        }
        if (tagsCsv != null && !tagsCsv.isBlank()) {
            List<String> tags = Arrays.stream(tagsCsv.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            if (!tags.isEmpty()) {
                // ANY tag: use in
                query.addCriteria(Criteria.where("tags").in(tags));
                // If you need "ALL tags", use:
                // query.addCriteria(Criteria.where("tags").all(tags));
            }
        }
        if (q != null && !q.isBlank()) {
            // simple case-insensitive substring search in title or body
            String pattern = ".*" + q.replaceAll("([\\\\.*+?\\[\\]^$(){}=!<>|:\\-])", "\\\\$1") + ".*";
            query.addCriteria(new Criteria().orOperator(
                    Criteria.where("title").regex(pattern, "i"),
                    Criteria.where("body").regex(pattern, "i")
            ));
        }
        if (fromIso != null && !fromIso.isBlank()) {
            try {
                Instant from = Instant.parse(fromIso);
                query.addCriteria(Criteria.where("createdAt").gte(from));
            } catch (DateTimeParseException ignored) {}
        }
        if (toIso != null && !toIso.isBlank()) {
            try {
                Instant to = Instant.parse(toIso);
                query.addCriteria(Criteria.where("createdAt").lte(to));
            } catch (DateTimeParseException ignored) {}
        }

        // paging & sorting:
        Pageable pageable = PageRequest.of(Math.max(0, page), Math.max(1, size), sort);
        long total = mongo.count(query, Post.class);
        query.with(pageable);

        List<Post> list = mongo.find(query, Post.class);
        return new PageImpl<>(list, pageable, total);
    }
}