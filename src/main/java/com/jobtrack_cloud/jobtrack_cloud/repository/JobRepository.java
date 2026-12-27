package com.jobtrack_cloud.jobtrack_cloud.repository;

import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository
        extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByStatus(String status);
    List<JobApplication> findByCompanyContainingIgnoreCase(String company);
List<JobApplication>findByJobTitleContainingIgnoreCase(String jobTitle);

}