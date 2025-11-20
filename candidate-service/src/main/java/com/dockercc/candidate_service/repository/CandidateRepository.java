package com.dockercc.candidate_service.repository;

import com.dockercc.candidate_service.entity.Candidate;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends ReactiveMongoRepository<Candidate, String> {
}
