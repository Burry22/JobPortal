
package com.project.jobportal;

import java.time.LocalDate;

public class Application {
    private int applicationId;
    private JobOpportunity job;
    private User applicant;
    private String status;
    private LocalDate appliedDate;
   // cons
    public Application(int applicationId, JobOpportunity job, User applicant) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null");
        }
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant cannot be null");
        }
        this.applicationId = applicationId;
        this.job = job;
        this.applicant = applicant;
        this.status = "Pending";
        this.appliedDate = LocalDate.now();
    }

    public void updateStatus(String newStatus) {
        if (newStatus == null || newStatus.isBlank()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }
        this.status = newStatus;
    }

    @Override
    public String toString() {
        return "Application #" + applicationId
                + "  Applicant: " + applicant.getName()
                + "  Job: " + job.getTitle()
                + "  Status: " + status
                + "  Date: " + appliedDate;
    }

    // Getters and setters
    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public JobOpportunity getJob() {
        return job;
    }

    public void setJob(JobOpportunity job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null.");
        }
        this.job = job;
    }

    public User getApplicant() {
        return applicant;
    }

    public void setApplicant(User applicant) {
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant cannot be null.");
        }
        this.applicant = applicant;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        updateStatus(status);
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(LocalDate appliedDate) {
        this.appliedDate = appliedDate;
    }
}