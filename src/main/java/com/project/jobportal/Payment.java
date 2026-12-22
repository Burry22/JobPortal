
package com.project.jobportal;

import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private Company company;
    private double amount;
    private LocalDate date;
    private String status;

    public Payment(int paymentId, Company company, double amount, LocalDate date) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null.");
        }
        this.paymentId = paymentId;
        this.company = company;
        setAmount(amount);
        this.date = (date != null) ? date : LocalDate.now();
        this.status = "Pending";
    }

    public void markPaid() {
        this.status = "Paid";
    }

    @Override
    public String toString() {
        return "Payment #" + paymentId
                + " | Company: " + company.getName()
                + " | Amount: " + amount
                + " | Date: " + date
                + " | Status: " + status;
    }

    // Getters and setters
    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        if (company == null) {
            throw new IllegalArgumentException("Company cannot be null.");
        }
        this.company = company;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0.");
        }
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }
        this.status = status;
    }
}