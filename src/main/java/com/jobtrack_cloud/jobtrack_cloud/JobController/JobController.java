
package com.jobtrack_cloud.jobtrack_cloud.JobController;

// Import required Spring MVC annotations
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import com.jobtrack_cloud.jobtrack_cloud.Service.JobService;
import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.http.HttpStatus;

// Imports for HTTP responses and URL path variables
import org.springframework.http.ResponseEntity;

// Previously used when creating the list inside the controller
// import java.util.ArrayList;

import java.util.List;

// Indicates that this class handles REST API requests
@RestController
public class JobController {

    // Dependency Injection:
    // The controller delegates business logic to JobService.
    private final JobService jobService;

    // Constructor Injection:
    // Spring automatically provides the JobService object.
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

    // GET: Retrieve all job applications
    // URL: /api/jobs
  /*  @GetMapping("/api/jobs")
    public List<JobApplication> getJobs() {

        // Delegate the retrieval operation to the service layer.
        // Returns all job applications as a JSON array.
        return jobService.getAllJobs();
    }*/
    @GetMapping("/api/jobs")
    public List<JobApplication> getAllJobs(
            @RequestParam(required = false) String status) {

        if (status != null) {
            return jobService.getJobsByStatus(status);
        }

        return jobService.getAllJobs();
    }

    // GET: Retrieve a specific job using its ID
    // Example URL: /api/jobs/1
    @GetMapping("/api/jobs/{id}")
    public ResponseEntity<JobApplication> getJobById(
            @PathVariable("id") Long id) {

        // @PathVariable extracts the ID from the URL.
        // Ask the service layer to find the requested job.
        JobApplication job = jobService.getJobById(id);

        // Return HTTP 404 if the job does not exist.
        if (job == null) {
            return ResponseEntity.notFound().build();
        }

        // Return HTTP 200 with the job application.
        return ResponseEntity.ok(job);
    }

    // POST: Create a new job application
    // URL: /api/jobs
    @PostMapping("/api/jobs")
    public ResponseEntity<JobApplication> addJob(
           @Valid @RequestBody JobApplication job) {

        // @RequestBody converts incoming JSON into a Java object.
        // Delegate the creation operation to JobService.
        JobApplication createdJob = jobService.addJob(job);

        // Return HTTP 201 Created with the newly created job.
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdJob);
    }

    // PUT: Update a job application by ID
    // Example URL: /api/jobs/1
    @PutMapping("/api/jobs/{id}")
    public ResponseEntity<JobApplication> updateJob(
            @PathVariable("id") Long id,
            @Valid@RequestBody JobApplication job) {

        // Receive the ID from the URL and updated data from JSON.
        // Delegate the update operation to the service layer.
        JobApplication updatedJob =
                jobService.updateJob(id, job);

        // Return HTTP 404 if the requested job does not exist.
        if (updatedJob == null) {
            return ResponseEntity.notFound().build();
        }

        // Return HTTP 200 with the updated job.
        return ResponseEntity.ok(updatedJob);
    }

    // DELETE: Remove a job application
    // Example URL: /api/jobs/1
    @DeleteMapping("/api/jobs/{id}")
    public ResponseEntity<Void> deleteJob(
            @PathVariable("id") Long id) {

        // The service returns true if the job was deleted.
        // It returns false if the job was not found.
        boolean deleted = jobService.deleteJob(id);

        // Return HTTP 404 if the job does not exist.
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        // Return HTTP 204 No Content after successful deletion.
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/api/jobs/search")
    public List<JobApplication> searchByCompany(
            @RequestParam String company) {

        return jobService.searchByCompany(company);
    }
    @GetMapping("/api/jobs/search/title")
    public List<JobApplication> searchByJobTitle(
            @RequestParam String jobTitle) {

        return jobService.searchByJobTitle(jobTitle);
    }
    @GetMapping("/api/jobs/sort")
    public List<JobApplication> getSortedJobs(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return jobService.getSortedJobs(sortBy, direction);
    }
    @PostMapping("/api/jobs/bulk")
    public ResponseEntity<List<JobApplication>> addJobs(
            @RequestBody List<@Valid JobApplication> jobs) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(jobService.addJobs(jobs));
    }
   /* @GetMapping("/api/jobs/page")
    public Page<JobApplication> getPaginatedJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return jobService.getPaginatedJobs(page, size);
    }*/
   @GetMapping("/api/jobs/page")
   public Page<JobApplication> getPaginatedJobs(
           @RequestParam(defaultValue = "0") int page,
           @RequestParam(defaultValue = "5") int size,
           @RequestParam(defaultValue = "id") String sortBy,
           @RequestParam(defaultValue = "asc") String direction) {

       return jobService.getPaginatedJobs(
               page, size, sortBy, direction);
   }
}
