package com.jobtrack_cloud.jobtrack_cloud.model;

public class JobApplication {

    private Long id;
    private String company;
    private String jobTitle;
    private String status;

    public JobApplication(Long id, String company,
                          String jobTitle, String status) {
        this.id = id;
        this.company = company;
        this.jobTitle = jobTitle;
        this.status = status;
    }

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
    }// Default constructor for object deserialization
    public JobApplication() {

    }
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
}