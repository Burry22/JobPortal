
package com.project.jobportal;

import java.time.LocalDate;

public class FreelanceJob extends JobOpportunity implements RemoteEligible {
    private double projectBudget;
    private int durationWeeks;
    private String timeZone;

    public FreelanceJob(int id, String title, Company company, LocalDate deadline,
                        double projectBudget, int durationWeeks, String timeZone) {
        super(id, title, company, projectBudget, deadline);
        this.projectBudget = projectBudget;
        setDurationWeeks(durationWeeks);
        this.timeZone = timeZone;
    }

    @Override
    public double calculateCompensation() {
        return projectBudget;
    }

    @Override
    public boolean canWorkRemotely() {
        return true;
    }

    @Override
    public String getTimeZone() {
        return timeZone;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Freelance");
        System.out.println("Project Budget: " + projectBudget);
        System.out.println("Duration (weeks): " + durationWeeks);
        System.out.println("Weekly Equivalent: " + (projectBudget / durationWeeks));
        System.out.println("Remote Allowed: Yes (" + timeZone + ")");
    }

    // Getters and setters
    public double getProjectBudget() {
        return projectBudget;
    }

    public void setProjectBudget(double projectBudget) {
        setSalary(projectBudget);
        this.projectBudget = projectBudget;
    }

    public int getDurationWeeks() {
        return durationWeeks;
    }

    public void setDurationWeeks(int durationWeeks) {
        if (durationWeeks <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0 weeks.");
        }
        this.durationWeeks = durationWeeks;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }
}
