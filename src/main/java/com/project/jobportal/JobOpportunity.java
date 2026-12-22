package com.project.jobportal;

import java.time.LocalDate;

public abstract class JobOpportunity implements Comparable<JobOpportunity> {
    private int id;
    private String title;
    private Company company;
    private double salary;
    private LocalDate deadline;
    private boolean open;

    public JobOpportunity(int id, String title, Company company, double salary, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.company = company;
        setSalary(salary);
        this.deadline = deadline;
        this.open = true;
    }

    // Abstract method: each subclass must implement its own compensation calculation
    public abstract double calculateCompensation();

    public void displayInfo() {
        System.out.println("Job ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Company: " + company.getName());
        System.out.println("Salary: " + salary);
        System.out.println("Deadline: " + deadline);
        System.out.println("Open: " + open);
    }

    @Override
    public int compareTo(JobOpportunity other) {
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString() {
        return "JobOpportunity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", company=" + company.getName() +
                ", salary=" + salary +
                ", deadline=" + deadline +
                ", open=" + open +
                '}';
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.salary = salary;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }
}