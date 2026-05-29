package com.hmm.recruit.dto;

import com.hmm.recruit.entity.Job;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record JobResponse(
        Long id,
        String title,
        String companyName,
        String industry,
        String department,
        String location,
        String employment,
        String experience,
        String salaryRange,
        String description,
        OffsetDateTime postedAt,
        LocalDate deadline
) {
    public static JobResponse from(Job job) {
        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getCompany().getName(),
                job.getCompany().getIndustry(),
                job.getDepartment(),
                job.getLocation(),
                job.getEmployment(),
                job.getExperience(),
                job.getSalaryRange(),
                job.getDescription(),
                job.getPostedAt(),
                job.getDeadline()
        );
    }
}
