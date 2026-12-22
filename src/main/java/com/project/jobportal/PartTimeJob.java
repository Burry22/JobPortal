
package com.project.jobportal;

import java.time.LocalDate;

public class PartTimeJob extends JobOpportunity {
    private int hoursPerWeek;
    private double hourlyRate;

    public PartTimeJob(int id, String title, Company company, LocalDate deadline,
                       int hoursPerWeek, double hourlyRate) {
        super(id, title, company, 0, deadline);
        setHoursPerWeek(hoursPerWeek);
        setHourlyRate(hourlyRate);
    }

    @Override
    public double calculateCompensation() {
        return hoursPerWeek * hourlyRate * 52;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Part-Time");
        System.out.println("Hours per Week: " + hoursPerWeek);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Annual Compensation: " + calculateCompensation());
    }

    // Getters and setters
    public int getHoursPerWeek() {
        return hoursPerWeek;
    }

    public void setHoursPerWeek(int hoursPerWeek) {
        if (hoursPerWeek < 0) {
            throw new IllegalArgumentException("Hours per week cannot be negative.");
        }
        this.hoursPerWeek = hoursPerWeek;
        setSalary(calculateCompensation());
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }
        this.hourlyRate = hourlyRate;
        setSalary(calculateCompensation());
    }
}