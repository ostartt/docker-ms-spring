package com.dockercc.candidate_service.service;

import com.dockercc.candidate_service.client.JobClient;
import com.dockercc.candidate_service.dto.CandidateDetailsDto;
import com.dockercc.candidate_service.dto.CandidateDto;
import com.dockercc.candidate_service.repository.CandidateRepository;
import com.dockercc.candidate_service.util.EntityDtoUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class CandidateService {

    @Autowired
    private JobClient client;

    @Autowired
    private CandidateRepository repository;

    public Flux<CandidateDto> all() {
        return this.repository.findAll()
                .map(EntityDtoUtil::toDto);
    }

    public Mono<CandidateDetailsDto> getById(String id) {
        return this.repository.findById(id)
                .map(EntityDtoUtil::toDetailsDto)
                .flatMap(this::addRecommendedJobs);
    }

    private Mono<CandidateDetailsDto> addRecommendedJobs(CandidateDetailsDto dto) {
        return this.client.getRecommendedJobs(dto.getSkills())
                .doOnNext(dto::setRecommendedJobs)
                .thenReturn(dto);
    }

    public Mono<CandidateDto> save(Mono<CandidateDto> mono) {
        return mono
                .map(EntityDtoUtil::toEntity)
                .flatMap(this.repository::save)
                .map(EntityDtoUtil::toDto);
    }
}