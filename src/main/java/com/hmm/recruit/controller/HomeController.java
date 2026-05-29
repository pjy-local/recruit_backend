package com.hmm.recruit.controller;

import com.hmm.recruit.dto.HomeStatsResponse;
import com.hmm.recruit.dto.JobResponse;
import com.hmm.recruit.service.HomeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HomeController {

    private final HomeService homeService;

    public HomeController(HomeService homeService) {
        this.homeService = homeService;
    }

    @GetMapping("/jobs/featured")
    public List<JobResponse> featuredJobs() {
        return homeService.getFeaturedJobs();
    }

    @GetMapping("/home/stats")
    public HomeStatsResponse stats() {
        return homeService.getStats();
    }
}
