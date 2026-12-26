package com.jobtrack_cloud.jobtrack_cloud.JobController;

import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JobController {

    @GetMapping("/api/jobs")
   /* public String GetJobs() {
        return "Welcome to JobTrack Cloud!";
    }*/

    public JobApplication getJobs() {

        return new JobApplication(
                1L,
                "SAP",
                "Java Backend Developer",
                "APPLIED"
        );}}
