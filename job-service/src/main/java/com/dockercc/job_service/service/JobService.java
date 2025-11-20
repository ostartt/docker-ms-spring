package com.dockercc.job_service.service;

import com.dockercc.job_service.dto.JobDto;
import com.dockercc.job_service.repository.JobRepository;
import com.dockercc.job_service.util.EntityDtoUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    public Flux<JobDto> allJobs() {
        return jobRepository.findAll()
                .map(EntityDtoUtil::toDto);
    }

    public Flux<JobDto> jobBySkills(Set<String> skills) {
        return jobRepository.findBySkillsIn(skills)
                .map(EntityDtoUtil::toDto);
    }

    public Mono<JobDto> save(Mono<JobDto> mono) {
        return mono.map(EntityDtoUtil::toEntity)
                .flatMap(jobRepository::save)
                .map(EntityDtoUtil::toDto);
    }
}
