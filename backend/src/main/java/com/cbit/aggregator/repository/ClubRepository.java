package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.Club;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClubRepository extends MongoRepository<Club, String> { }
