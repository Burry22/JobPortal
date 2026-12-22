
package com.project.jobportal;

import java.time.LocalDate;
import java.util.List;

public class TestMain {
    public static void main(String[] args) {
        PortalManager portal = new PortalManager();

        // 1. Add companies & user
        Company c1 = new Company(1, "TechNova", "Software", "hr@technova.com");
        Company c2 = new Company(2, "CloudPeak", "Cloud Computing", "jobs@cloudpeak.com");
        portal.addCompany(c1);
        portal.addCompany(c2);

        User u1 = new User(101, "Baraah", "baraah@example.com", "Java, JavaFX, SQL");
        portal.addUser(u1);

        // 2. Add different job types (Polymorphism)
        portal.addJob(new FullTimeJob(1, "Java Developer", c1, 60000, LocalDate.of(2027, 1, 15),
                10000, "Health Insurance", true, "EET"));
        portal.addJob(new FreelanceJob(2, "UI Designer", c2, LocalDate.of(2027, 1, 10),
                15000, 6, "UTC"));
        portal.addJob(new PartTimeJob(3, "QA Tester", c1, LocalDate.of(2027, 2, 1),
                20, 25));
        portal.addJob(new Internship(4, "Backend Intern", c2, 3000, LocalDate.of(2027, 1, 25),
                3, true));
        portal.addJob(new FullTimeJob(5, "On-site Support", c1, 40000, LocalDate.of(2027, 1, 30),
                2000, "Transport", false, "EET"));

        System.out.println("=== ALL JOBS (BEFORE SORTING) ===");
        portal.displayAllJobs();

        // 3. Generic Sort (lowest to highest salary)
        portal.sortJobs();
        System.out.println("=== ALL JOBS (AFTER GENERIC SORT BY SALARY) ===");
        portal.displayAllJobs();

        // 4. Filter RemoteEligible jobs
        System.out.println("=== REMOTE-ELIGIBLE JOBS ===");
        List<JobOpportunity> remoteJobs = portal.getRemoteJobs();
        for (JobOpportunity job : remoteJobs) {
            System.out.println(job.getId() + " - " + job.getTitle() + " (" + job.getCompany().getName() + ")");
        }

        // 5. Exception Handling: duplicate application
        System.out.println("\n=== APPLICATION & CUSTOM EXCEPTION TEST ===");
        try {
            Application a1 = portal.applyForJob(101, 1);
            System.out.println("Success: " + a1);
            portal.applyForJob(101, 1); // Should throw DuplicateApplicationException
        } catch (DuplicateApplicationException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        // 6. Exception Handling: negative salary
        System.out.println("\n=== VALIDATION EXCEPTION TEST ===");
        try {
            new FullTimeJob(99, "Invalid Job", c1, -5000, LocalDate.of(2027, 3, 1),
                    0, "None", false, "EET");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }

        // 7. Payment
        System.out.println("\n=== PAYMENTS ===");
        Payment p1 = portal.recordPayment(1, 5000);
        p1.markPaid();
        portal.displayAllPayments();
    }
}