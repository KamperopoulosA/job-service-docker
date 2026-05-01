package com.example.job_service.util;

import com.example.job_service.dto.JobDto;
import com.example.job_service.entity.Job;
import org.springframework.beans.BeanUtils;

public class EntityDtoUtil {

    public static JobDto toDto(Job job){
        JobDto dto = new JobDto();
        BeanUtils.copyProperties(job,dto);
        return dto;
    }

    public static Job toEntity(JobDto jobDto){
        Job job = new Job();
        BeanUtils.copyProperties(jobDto,job);
        return job;
    }
}
