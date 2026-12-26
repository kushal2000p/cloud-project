package com.jobtrack_cloud.jobtrack_cloud.JobController;

import com.jobtrack_cloud.jobtrack_cloud.Service.JobService;
import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Imports for GET by ID
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

// Previously used when creating the list inside the controller
// import java.util.ArrayList;

import java.util.List;

@RestController
public class JobController {

    // Dependency Injection
    private final JobService jobService;

    // Constructor Injection
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    /*
     * OLD IMPLEMENTATION:
     * Creating job application data inside the controller.
     *
     * We moved this logic to JobService to follow
     * separation of concerns.
     */

    /*
    @GetMapping("/api/jobs")
    public List<JobApplication> getJobs() {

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
    }
    */

    // CURRENT IMPLEMENTATION: Retrieve all jobs
    @GetMapping("/api/jobs")
    public List<JobApplication> getJobs() {
        return jobService.getAllJobs();
    }

    // Retrieve a specific job using its ID
    @GetMapping("/api/jobs/{id}")
    public ResponseEntity<JobApplication> getJobById(
            @PathVariable("id") Long id) {

        JobApplication job = jobService.getJobById(id);

        // Return HTTP 404 if the job does not exist
        if (job == null) {
            return ResponseEntity.notFound().build();
        }

        // Return HTTP 200 with the job application
        return ResponseEntity.ok(job);
    }
}