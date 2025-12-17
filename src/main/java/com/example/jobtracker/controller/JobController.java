package com.example.jobtracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.jobtracker.dto.JobRequest;
import com.example.jobtracker.model.Job;
import com.example.jobtracker.service.JobService;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    public Job createJob(@RequestBody JobRequest request) {
        return jobService.saveJob(request);
    }
}

