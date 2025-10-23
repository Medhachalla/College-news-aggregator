package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.AlumniProfile;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface AlumniRepository extends MongoRepository<AlumniProfile, String> {
    // useful convenience queries you can add
    Optional<AlumniProfile> findByDomains(String domains);
    // batch is stored as a String in the model, so use String here
    List<AlumniProfile> findByBatch(String Batch);
}
