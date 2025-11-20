package com.dockercc.job_service.util;

import com.dockercc.job_service.dto.JobDto;
import com.dockercc.job_service.entity.Job;

import org.springframework.beans.BeanUtils;

public class EntityDtoUtil {
    public static JobDto toDto(Job job) {
        JobDto dto = new JobDto();
        BeanUtils.copyProperties(job, dto);
        dto.setHostName(AppUtil.getHostName());
        return dto;
    }

    public static Job toEntity(JobDto dto) {
        Job job = new Job();
        BeanUtils.copyProperties(dto, job);
        dto.setHostName(AppUtil.getHostName());
        return job;
    }
}
