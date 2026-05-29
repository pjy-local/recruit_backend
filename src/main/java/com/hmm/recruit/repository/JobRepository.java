package com.hmm.recruit.repository;

import com.hmm.recruit.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    @Query("""
        SELECT j FROM Job j
        JOIN FETCH j.company
        WHERE j.featured = true
        ORDER BY j.postedAt DESC
        """)
    List<Job> findFeaturedJobs();

    long countByFeaturedTrue();

    @Query("SELECT COUNT(DISTINCT j.company.id) FROM Job j")
    long countDistinctCompanies();
}
