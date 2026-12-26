package com.jobtrack_cloud.jobtrack_cloud.JobController;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.jobtrack_cloud.jobtrack_cloud.Service.JobService;
import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;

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
    // POST: Create a new job application
    @PostMapping("/api/jobs")
    public ResponseEntity<JobApplication> addJob(
            @RequestBody JobApplication job) {

        JobApplication createdJob = jobService.addJob(job);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdJob);
    }
    // PUT: Update a job application by ID
    @PutMapping("/api/jobs/{id}")
    public ResponseEntity<JobApplication> updateJob(
            @PathVariable("id") Long id,
            @RequestBody JobApplication job) {

        JobApplication updatedJob =
                jobService.updateJob(id, job);

        if (updatedJob == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedJob);
    }
    // DELETE: Remove a job application
    @DeleteMapping("/api/jobs/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable("id") Long id) {

        boolean deleted = jobService.deleteJob(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }}