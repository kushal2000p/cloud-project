package com.jobtrack_cloud.jobtrack_cloud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "job_applications")
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Company validation
    @NotBlank(message = "Company name is required")
    @Size(max = 100, message = "Company name cannot exceed 100 characters")
    private String company;

    // Job title validation
    @NotBlank(message = "Job title is required")
    @Size(max = 100, message = "Job title cannot exceed 100 characters")
    private String jobTitle;

    // Status validation
    @NotBlank(message = "Status is required")
    @Pattern(
            regexp = "APPLIED|INTERVIEW|OFFERED|REJECTED",
            message = "Status must be APPLIED, INTERVIEW, OFFERED or REJECTED"
    )
    private String status;

    // Default constructor required by JPA
    public JobApplication() {
    }

    // Parameterized constructor
    public JobApplication(Long id, String company,
                          String jobTitle, String status) {
        this.id = id;
        this.company = company;
        this.jobTitle = jobTitle;
        this.status = status;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}/*private String company;
private String jobTitle;
private String status;
*/