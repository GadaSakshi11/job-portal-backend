package com.sakshi.jobportal.controller;

import com.sakshi.jobportal.entity.Job;
import com.sakshi.jobportal.repository.JobRepository;
import com.sakshi.jobportal.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobController(JobRepository jobRepository, UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    // CREATE JOB
    @PostMapping("/{userId}")
    public Job createJob(@PathVariable Long userId, @RequestBody Job job) {
        job.setRecruiter(userRepository.findById(userId).orElseThrow());
        return jobRepository.save(job);
    }

    // GET ALL JOBS
    @GetMapping
    public List<Job> getJobs() {
        return jobRepository.findAll();
    }
}