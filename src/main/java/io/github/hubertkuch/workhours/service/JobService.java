package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.Job;
import io.github.hubertkuch.workhours.repository.JobRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@Transactional
public class JobService {

    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job updateJob(UUID id, String name, BigDecimal rate) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Job not found with id: " + id));
        job.update(name, rate);
        return job;
    }
}
