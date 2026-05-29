package com.hmm.recruit.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(length = 80)
    private String department;

    @Column(nullable = false, length = 100)
    private String location;

    @Column(nullable = false, length = 30)
    private String employment;

    @Column(length = 50)
    private String experience;

    @Column(name = "salary_range", length = 80)
    private String salaryRange;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_featured", nullable = false)
    private boolean featured;

    @Column(name = "posted_at", nullable = false)
    private OffsetDateTime postedAt;

    private LocalDate deadline;

    public Long getId() { return id; }
    public Company getCompany() { return company; }
    public String getTitle() { return title; }
    public String getDepartment() { return department; }
    public String getLocation() { return location; }
    public String getEmployment() { return employment; }
    public String getExperience() { return experience; }
    public String getSalaryRange() { return salaryRange; }
    public String getDescription() { return description; }
    public boolean isFeatured() { return featured; }
    public OffsetDateTime getPostedAt() { return postedAt; }
    public LocalDate getDeadline() { return deadline; }
}
