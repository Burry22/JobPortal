
package com.project.jobportal;

import java.time.LocalDate;

public class FullTimeJob extends JobOpportunity implements RemoteEligible {
    private double annualBonus;
    private String benefits;
    private boolean remoteAllowed;
    private String timeZone;

    public FullTimeJob(int id, String title, Company company, double salary,
                       LocalDate deadline, double annualBonus, String benefits,
                       boolean remoteAllowed, String timeZone) {
        super(id, title, company, salary, deadline);
        setAnnualBonus(annualBonus);
        this.benefits = benefits;
        this.remoteAllowed = remoteAllowed;
        this.timeZone = timeZone;
    }

    @Override
    public double calculateCompensation() {
        return getSalary() + annualBonus;
    }

    @Override
    public boolean canWorkRemotely() {
        return remoteAllowed;
    }

    @Override
    public String getTimeZone() {
        return timeZone;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Full-Time");
        System.out.println("Annual Bonus: " + annualBonus);
        System.out.println("Total Compensation: " + calculateCompensation());
        System.out.println("Benefits: " + benefits);
        System.out.println("Remote Allowed: " + (remoteAllowed ? "Yes (" + timeZone + ")" : "No"));
    }

    // Getters and setters
    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        if (annualBonus < 0) {
            throw new IllegalArgumentException("Annual bonus cannot be negative.");
        }
        this.annualBonus = annualBonus;
    }

    public String getBenefits() {
        return benefits;
    }

    public void setBenefits(String benefits) {
        this.benefits = benefits;
    }

    public boolean isRemoteAllowed() {
        return remoteAllowed;
    }

    public void setRemoteAllowed(boolean remoteAllowed) {
        this.remoteAllowed = remoteAllowed;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }
}