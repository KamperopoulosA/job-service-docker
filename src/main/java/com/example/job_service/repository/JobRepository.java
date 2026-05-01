package com.example.job_service.repository;

import com.example.job_service.entity.Job;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.util.Set;

public interface JobRepository extends ReactiveCrudRepository<Job,String> {

    Flux<Job> findBySkillsIn(Set<String> skills);

}
