package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Club;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
import java.util.List;

public interface ClubRepository extends MongoRepository<Club, String> {
    Optional<Club> findByNameIgnoreCase(String name);
    List<Club> findByCategoriesIn(List<String> categories);
}
