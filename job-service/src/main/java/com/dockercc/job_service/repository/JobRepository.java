package com.dockercc.job_service.repository;

import com.dockercc.job_service.entity.Job;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

import reactor.core.publisher.Flux;

@Repository
public interface JobRepository extends ReactiveMongoRepository<Job, String> {
    Flux<Job> findBySkillsIn(Set<String> skills);
}
