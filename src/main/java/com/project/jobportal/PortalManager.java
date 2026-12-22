
package com.project.jobportal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PortalManager {
    private final List<JobOpportunity> jobs;
    private final List<Company> companies;
    private final List<User> users;
    private final List<Application> applications;
    private final List<Payment> payments;

    private int nextApplicationId;
    private int nextPaymentId;

    public PortalManager() {
        this.jobs = new ArrayList<>();
        this.companies = new ArrayList<>();
        this.users = new ArrayList<>();
        this.applications = new ArrayList<>();
        this.payments = new ArrayList<>();
        this.nextApplicationId = 1;
        this.nextPaymentId = 1;
    }

    // --- Jobs ---
    public void addJob(JobOpportunity job) {
        if (job == null) {
            throw new IllegalArgumentException("Job cannot be null.");
        }
        if (findJobById(job.getId()) != null) {
            throw new IllegalArgumentException("A job with ID " + job.getId() + " already exists.");
        }
        jobs.add(job);
    }

    public boolean removeJob(int jobId) {
        return jobs.removeIf(job -> job.getId() == jobId);
    }

    public JobOpportunity findJobById(int jobId) {
        for (JobOpportunity job : jobs) {
            if (job.getId() == jobId) {
                return job;
            }
        }
        return null;
    }

    public void displayAllJobs() {
        if (jobs.isEmpty()) {
            System.out.println("No jobs available.");
            return;
        }
        for (JobOpportunity job : jobs) {
            job.displayInfo(); // Polymorphism
            System.out.println("------------------------------------");
        }
    }

    public void sortJobs() {
        SortUtils.genericSort(jobs);
    }

    public List<JobOpportunity> getRemoteJobs() {
        List<JobOpportunity> remoteJobs = new ArrayList<>();
        for (JobOpportunity job : jobs) {
            if (job instanceof RemoteEligible) {
                RemoteEligible eligible = (RemoteEligible) job;
                if (eligible.canWorkRemotely()) {
                    remoteJobs.add(job);
                }
            }
        }
        return remoteJobs;
    }

    // --- Companies ---
    public void addCompany(Company company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null.");
        }
        if (findCompanyById(company.getCompanyId()) != null) {
            throw new IllegalArgumentException("A company with ID " + company.getCompanyId() + " already exists.");
        }
        companies.add(company);
    }

    public Company findCompanyById(int id) {
        for (Company company : companies) {
            if (company.getCompanyId() == id) {
                return company;
            }
        }
        return null;
    }

    // --- Users ---
    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        if (findUserById(user.getUserId()) != null) {
            throw new IllegalArgumentException("A user with ID " + user.getUserId() + " already exists.");
        }
        users.add(user);
    }

    public User findUserById(int id) {
        for (User user : users) {
            if (user.getUserId() == id) {
                return user;
            }
        }
        return null;
    }

    // --- Applications ---
    public Application applyForJob(int userId, int jobId) throws DuplicateApplicationException {
        User user = findUserById(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found with ID: " + userId);
        }
        JobOpportunity job = findJobById(jobId);
        if (job == null) {
            throw new IllegalArgumentException("Job not found with ID: " + jobId);
        }
        if (!job.isOpen()) {
            throw new IllegalStateException("This job is closed: " + job.getTitle());
        }
        if (hasUserApplied(userId, jobId)) {
            throw new DuplicateApplicationException(
                    "User " + user.getName() + " has already applied for " + job.getTitle() + "."
            );
        }
        Application application = new Application(nextApplicationId++, job, user);
        applications.add(application);
        return application;
    }

    public boolean hasUserApplied(int userId, int jobId) {
        for (Application app : applications) {
            if (app.getApplicant().getUserId() == userId && app.getJob().getId() == jobId) {
                return true;
            }
        }
        return false;
    }

    public List<Application> getApplicationsForUser(int userId) {
        List<Application> result = new ArrayList<>();
        for (Application app : applications) {
            if (app.getApplicant().getUserId() == userId) {
                result.add(app);
            }
        }
        return result;
    }

    // --- Payments ---
    public Payment recordPayment(int companyId, double amount) {
        Company company = findCompanyById(companyId);
        if (company == null) {
            throw new IllegalArgumentException("Company not found with ID: " + companyId);
        }
        Payment payment = new Payment(nextPaymentId++, company, amount, LocalDate.now());
        payments.add(payment);
        return payment;
    }

    public void displayAllPayments() {
        if (payments.isEmpty()) {
            System.out.println("No payments recorded.");
            return;
        }
        for (Payment payment : payments) {
            System.out.println(payment);
        }
    }

    // --- Getters ---
    public List<JobOpportunity> getJobs() {
        return jobs;
    }

    public List<Company> getCompanies() {
        return companies;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Application> getApplications() {
        return applications;
    }

    public List<Payment> getPayments() {
        return payments;
    }
}