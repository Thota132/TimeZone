package com.example.jobtracker.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.jobtracker.dto.JobRequest;
import com.example.jobtracker.model.Job;
import com.example.jobtracker.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public Job saveJob(JobRequest request) {

        // EST Zone
        ZoneId estZone = ZoneId.of("America/New_York");

        // Target Zone from frontend
        ZoneId targetZone = ZoneId.of(request.getZone());

        // Parse date & time
        LocalDate date = LocalDate.parse(request.getDate());
        LocalTime time = LocalTime.parse(request.getTime());

        // Combine date + time + EST
        ZonedDateTime estDateTime = ZonedDateTime.of(date, time, estZone);

        // Convert to target zone
        ZonedDateTime convertedDateTime = estDateTime.withZoneSameInstant(targetZone);

        // Format time
        String formattedTime = convertedDateTime.format(DateTimeFormatter.ofPattern("HH:mm"));

        Job job = new Job();
        job.setName(request.getName());
        job.setCompany(request.getCompany());
        job.setJobRole(request.getJobRole());
        job.setDate(request.getDate());
        job.setTime(formattedTime);
        job.setTimeZone(request.getZone());
        job.setSalary(request.getSalary());

        return jobRepository.save(job);
    }
}
