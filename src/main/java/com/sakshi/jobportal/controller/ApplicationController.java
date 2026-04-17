package com.sakshi.jobportal.controller;

import com.sakshi.jobportal.entity.JobApplication;
import com.sakshi.jobportal.repository.ApplicationRepository;
import com.sakshi.jobportal.repository.JobRepository;
import com.sakshi.jobportal.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public ApplicationController(ApplicationRepository applicationRepository,
                                 UserRepository userRepository,
                                 JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    // APPLY TO JOB
    @PostMapping("/{userId}/{jobId}")
    public JobApplication applyJob(@PathVariable Long userId, @PathVariable Long jobId) {
        JobApplication app = new JobApplication();
        app.setApplicant(userRepository.findById(userId).orElseThrow());
        app.setJob(jobRepository.findById(jobId).orElseThrow());
        app.setStatus("APPLIED");
        return applicationRepository.save(app);
    }

    // GET USER APPLICATIONS
    @GetMapping("/user/{userId}")
    public List<JobApplication> getApplications(@PathVariable Long userId) {
        return applicationRepository.findByApplicantId(userId);
    }
}