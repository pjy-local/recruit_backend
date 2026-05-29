package com.hmm.recruit.service;

import com.hmm.recruit.dto.HomeStatsResponse;
import com.hmm.recruit.dto.JobResponse;
import com.hmm.recruit.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class HomeService {

    private final JobRepository jobRepository;

    public HomeService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public List<JobResponse> getFeaturedJobs() {
        return jobRepository.findFeaturedJobs().stream()
                .map(JobResponse::from)
                .toList();
    }

    public HomeStatsResponse getStats() {
        return new HomeStatsResponse(
                jobRepository.count(),
                jobRepository.countByFeaturedTrue(),
                jobRepository.countDistinctCompanies()
        );
    }
}
