
package com.project.jobportal;

import java.time.LocalDate;

public class Internship extends JobOpportunity {
    private int durationMonths;
    private boolean paid;

    public Internship(int id, String title, Company company, double monthlyStipend,
                      LocalDate deadline, int durationMonths, boolean paid) {
        super(id, title, company, paid ? monthlyStipend : 0, deadline);
        setDurationMonths(durationMonths);
        this.paid = paid;
    }

    @Override
    public double calculateCompensation() {
        return paid ? getSalary() * durationMonths : 0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Internship");
        System.out.println("Duration (months): " + durationMonths);
        System.out.println("Paid: " + (paid ? "Yes" : "No"));
        System.out.println("Total Compensation: " + calculateCompensation());
    }

    // Getters and setters
    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        if (durationMonths <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0 months.");
        }
        this.durationMonths = durationMonths;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
        if (!paid) {
            setSalary(0);
        }
    }
}