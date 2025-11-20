package com.dockercc.candidate_service.util;

import com.dockercc.candidate_service.dto.CandidateDetailsDto;
import com.dockercc.candidate_service.dto.CandidateDto;
import com.dockercc.candidate_service.entity.Candidate;

import org.springframework.beans.BeanUtils;

public class EntityDtoUtil {
    public static CandidateDto toDto(Candidate candidate) {
        CandidateDto dto = new CandidateDto();
        BeanUtils.copyProperties(candidate, dto);
        dto.setHostName(AppUtil.getHostName());
        return dto;
    }

    public static CandidateDetailsDto toDetailsDto(Candidate candidate) {
        CandidateDetailsDto dto = new CandidateDetailsDto();
        BeanUtils.copyProperties(candidate, dto);
        dto.setHostName(AppUtil.getHostName());
        return dto;
    }

    public static Candidate toEntity(CandidateDto dto) {
        Candidate candidate = new Candidate();
        BeanUtils.copyProperties(dto, candidate);
        return candidate;
    }
}
