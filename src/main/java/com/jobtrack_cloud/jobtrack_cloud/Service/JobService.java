
package com.jobtrack_cloud.jobtrack_cloud.Service;

import com.jobtrack_cloud.jobtrack_cloud.exception.JobNotFoundException;
import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import com.jobtrack_cloud.jobtrack_cloud.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

// Previously required for in-memory storage
// import java.util.ArrayList;

import java.util.List;

@Service
public class JobService {

    /*
     * DAY 1 IMPLEMENTATION:
     * Created a new list on every GET request.
     *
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
    }
    */

    /*
     * DAY 2 IMPLEMENTATION:
     * In-memory storage using ArrayList.
     * Data was lost whenever the application restarted.

    private final List<JobApplication> jobs = new ArrayList<>();

    private long nextId = 4L;

    // Constructor: initializes sample data
    public JobService() {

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
    }

    // Retrieve all jobs
    public List<JobApplication> getAllJobs() {
        return jobs;
    }

    // Retrieve a specific job
    public JobApplication getJobById(Long id) {

        for (JobApplication job : getAllJobs()) {
            if (job.getId().equals(id)) {
                return job;
            }
        }

        return null;
    }

    // Create a new job
    public JobApplication addJob(JobApplication job) {

        JobApplication newJob = new JobApplication(
                nextId++,
                job.getCompany(),
                job.getJobTitle(),
                job.getStatus()
        );

        jobs.add(newJob);

        return newJob;
    }

    // Update an existing job
    public JobApplication updateJob(
            Long id, JobApplication updatedJob) {

        JobApplication existingJob = getJobById(id);

        if (existingJob == null) {
            return null;
        }

        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setJobTitle(updatedJob.getJobTitle());
        existingJob.setStatus(updatedJob.getStatus());

        return existingJob;
    }

    // Delete a job
    public boolean deleteJob(Long id) {

        JobApplication existingJob = getJobById(id);

        if (existingJob == null) {
            return false;
        }

        jobs.remove(existingJob);

        return true;
    }
    */

    // ========================================
    // DAY 3: MYSQL DATABASE IMPLEMENTATION
    // ========================================

    // Dependency Injection:
    // Repository handles all database operations.
    private final JobRepository jobRepository;

    // Constructor Injection:
    // Spring automatically provides the repository.
    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    // READ: Retrieve all job applications from MySQL
    public List<JobApplication> getAllJobs() {

        return jobRepository.findAll();
    }

    // READ: Retrieve a specific job by primary key
    //public JobApplication getJobById(Long id) {

        // Return null if the requested job does not exist.
       // return jobRepository.findById(id).orElse(null);
    //}public JobApplication getJobById(Long id) {
    //
    //    return jobRepository.findById(id)
    //            .orElseThrow(() -> new JobNotFoundException(
    //                    "Job application not found with ID: " + id
    //            ));
    //}
        public JobApplication getJobById(Long id) {

            return jobRepository.findById(id)
                    .orElseThrow(() -> new JobNotFoundException(
                            "Job application not found with ID: " + id
                    ));
        }

    // CREATE: Save a new job application to MySQL
    public JobApplication addJob(JobApplication job) {

        // MySQL automatically generates the primary key.
        // Clear any ID supplied by the client.
        job.setId(null);

        // INSERT the new job into the database.
        return jobRepository.save(job);
    }

    // UPDATE: Modify an existing job application
    public JobApplication updateJob(
            Long id, JobApplication updatedJob) {

        // Retrieve the existing job from MySQL.
        JobApplication existingJob = getJobById(id);

        // Return null if the job does not exist.
        if (existingJob == null) {
            return null;
        }

        // Update the existing object's properties.
        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setJobTitle(updatedJob.getJobTitle());
        existingJob.setStatus(updatedJob.getStatus());

        // Save the updated object to the database.
        return jobRepository.save(existingJob);
    }

    // DELETE: Remove a job application from MySQL
    public boolean deleteJob(Long id) {

        // Check whether the job exists.
        JobApplication existingJob = getJobById(id);

        if (existingJob == null) {
            return false;
        }

        // Delete the existing job from the database.
        jobRepository.delete(existingJob);

        return true;
    }
    public List<JobApplication> getJobsByStatus(String status) {
        return jobRepository.findByStatus(status);
    }
    public List<JobApplication> searchByCompany(String company) {
        return jobRepository.findByCompanyContainingIgnoreCase(company);
    }public List<JobApplication> searchByJobTitle(String jobTitle) {
        return jobRepository
                .findByJobTitleContainingIgnoreCase(jobTitle);
    }
    public List<JobApplication> getSortedJobs(
            String sortBy, String direction) {

        // Allow sorting only by valid entity fields
        if (!List.of("id", "company", "jobTitle", "status")
                .contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sorting field");
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return jobRepository.findAll(sort);
    }
    public List<JobApplication> addJobs(List<JobApplication> jobs) {
        return jobRepository.saveAll(jobs);
    }
   /* public Page<JobApplication> getPaginatedJobs(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return jobRepository.findAll(pageable);
    }*/
   public Page<JobApplication> getPaginatedJobs(
           int page, int size, String sortBy, String direction) {

       // Validate page number
       if (page < 0) {
           throw new IllegalArgumentException(
                   "Page number cannot be negative");
       }

       // Validate page size
       if (size < 1 || size > 100) {
           throw new IllegalArgumentException(
                   "Page size must be between 1 and 100");
       }

       // Validate sorting field
       if (!List.of("id", "company", "jobTitle", "status")
               .contains(sortBy)) {
           throw new IllegalArgumentException(
                   "Invalid sorting field");
       }

       // Validate sorting direction
       if (!direction.equalsIgnoreCase("asc")
               && !direction.equalsIgnoreCase("desc")) {
           throw new IllegalArgumentException(
                   "Direction must be asc or desc");
       }

       // Create sorting object
       Sort sort = direction.equalsIgnoreCase("desc")
               ? Sort.by(sortBy).descending()
               : Sort.by(sortBy).ascending();

       // Ensure consistent ordering when values are equal
       if (!sortBy.equals("id")) {
           sort = sort.and(Sort.by("id"));
       }

       // Combine pagination and sorting
       Pageable pageable = PageRequest.of(page, size, sort);

       return jobRepository.findAll(pageable);
   }

}
