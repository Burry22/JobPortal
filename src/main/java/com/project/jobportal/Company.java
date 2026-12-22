package com.project.jobportal;

public class Company {
    private int companyId;
    private String name;
    private String industry;
    private String email;

    public Company(int companyId, String name, String industry, String email) {
        this.companyId = companyId;
        this.name = name;
        this.industry = industry;
        this.email = email;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return name + " (" + industry + ")";
    }
}