package com.hmm.recruit.dto;

public record HomeStatsResponse(
        long totalJobs,
        long featuredJobs,
        long partnerCompanies
) {
}
