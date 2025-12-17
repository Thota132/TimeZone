package com.example.jobtracker.dto;

public class JobRequest {

    private String name;
    private String company;
    private String jobRole;
    private String date;
    private String time;     // EST time
    private String zone;     // target zone
    private double salary;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
