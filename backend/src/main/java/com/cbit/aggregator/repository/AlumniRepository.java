package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.AlumniProfile;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AlumniRepository extends MongoRepository<AlumniProfile, String> { }
