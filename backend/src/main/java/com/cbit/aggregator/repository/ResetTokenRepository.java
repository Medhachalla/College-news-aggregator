package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.ResetToken;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface ResetTokenRepository extends MongoRepository<ResetToken, String> {
    Optional<ResetToken> findByToken(String token);
}

