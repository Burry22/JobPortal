package com.project.jobportal;

/*
— userld: int
— name: String
— email: String

— skills: String
+ user(id, name, email, skills)
+ toString(): String
+ getters/setters()  */
public class User {
    private int userId;
    private String name;
    private String email;
    private String skills;

    //constructor
    public User(int userId, String name, String email, String skills) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.skills = skills;

    }

    //getters and setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User [userId=" + userId + ", name=" + name + ", email=" + email + ", skills=" + skills + "]";
    }


}
