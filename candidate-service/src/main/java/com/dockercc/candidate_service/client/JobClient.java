package com.dockercc.candidate_service.client;

import com.dockercc.candidate_service.dto.JobDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.List;
import java.util.Set;

import reactor.core.publisher.Mono;

@Service
public class JobClient {
    private final WebClient webClient;

    public JobClient(@Value("${job.service.url}") String baseUrl) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
    }

    public Mono<List<JobDto>> getRecommendedJobs(Set<String> skills) {
        return this.webClient.get()
                .uri(uriBuilder -> uriBuilder.path("search").queryParam("skills", skills).build())
                .retrieve()
                .bodyToFlux(JobDto.class)
                .collectList()
                .onErrorReturn(Collections.emptyList());
    }
}
