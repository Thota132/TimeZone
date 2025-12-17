package com.example.jobtracker.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.jobtracker.model.Job;

public interface JobRepository extends MongoRepository<Job, String> {
}
