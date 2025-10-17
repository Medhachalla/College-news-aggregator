package com.cbit.aggregator.repository;

import com.cbit.aggregator.model.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuditLogRepository extends MongoRepository<AuditLog, String> { }

