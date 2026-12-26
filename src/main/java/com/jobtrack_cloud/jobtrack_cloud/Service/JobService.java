package com.jobtrack_cloud.jobtrack_cloud.Service;

import com.jobtrack_cloud.jobtrack_cloud.model.JobApplication;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobService {

    /*
     * OLD IMPLEMENTATION:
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

    // In-memory storage
    private final List<JobApplication> jobs = new ArrayList<>();

    // ID for the next job application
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
    }// UPDATE: Modify an existing job application
    public JobApplication updateJob(
            Long id, JobApplication updatedJob) {

        JobApplication existingJob = getJobById(id);

        // Check whether the job exists
        if (existingJob == null) {
            return null;
        }

        // Update existing object using setters
        existingJob.setCompany(updatedJob.getCompany());
        existingJob.setJobTitle(updatedJob.getJobTitle());
        existingJob.setStatus(updatedJob.getStatus());

        return existingJob;
    }
    // DELETE: Remove a job application by ID
    public boolean deleteJob(Long id) {

        JobApplication existingJob = getJobById(id);

        if (existingJob == null) {
            return false;
        }

        jobs.remove(existingJob);

        return true;
    }
}