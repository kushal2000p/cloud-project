package com.jobtrack_cloud.jobtrack_cloud.Service;

import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    public List<JobApplication> getAllJobs() {

        List<JobApplication> jobs = new ArrayList<>();

        jobs.add(new JobApplication(
                1L, "SAP",
                "Java Backend Developer", "APPLIED"
        ));

        jobs.add(new JobApplication(
                2L, "Bosch",
                "Software Engineer", "INTERVIEW"
        ));

        jobs.add(new JobApplication(
                3L, "Siemens",
                "Cloud Developer", "OFFERED"
        ));

        return jobs;
    }public JobApplication getJobById(Long id){
        for (JobApplication allJob : getAllJobs()) {
            if(allJob.getId().equals(id)){
                return allJob;
            }

        }return null;
    }

}