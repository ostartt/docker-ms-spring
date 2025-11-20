package com.dockercc.candidate_service.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Set;

import lombok.Data;

@Data
@Document
public class Candidate {
    @Id
    private String id;
    private String name;
    private Set<String> skills;
}
