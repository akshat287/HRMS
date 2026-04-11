package com.peoplefirst.hrms.module.recruitment.controller;

import com.peoplefirst.hrms.module.recruitment.dto.*;
import com.peoplefirst.hrms.module.recruitment.entity.*;
import com.peoplefirst.hrms.module.recruitment.service.RecruitmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/recruitment")
@RequiredArgsConstructor
public class RecruitmentController {

    private final RecruitmentService recruitmentService;

    // POST: /api/recruitment/jobs
    @PostMapping("/jobs")
    public ResponseEntity<JobPosting> createJob(@RequestBody JobPostingDTO dto) {
        return new ResponseEntity<>(recruitmentService.createJobPosting(dto), HttpStatus.CREATED);
    }

    // GET: /api/recruitment/jobs/open
    @GetMapping("/jobs/open")
    public ResponseEntity<List<JobPosting>> getOpenJobs() {
        return ResponseEntity.ok(recruitmentService.getOpenJobs());
    }

    // POST: /api/recruitment/candidates
    @PostMapping("/candidates")
    public ResponseEntity<Candidate> registerCandidate(@RequestBody CandidateDTO dto) {
        return new ResponseEntity<>(recruitmentService.registerCandidate(dto), HttpStatus.CREATED);
    }

    // POST: /api/recruitment/applications
    @PostMapping("/applications")
    public ResponseEntity<JobApplication> applyForJob(@RequestBody JobApplicationDTO dto) {
        return new ResponseEntity<>(recruitmentService.applyForJob(dto), HttpStatus.CREATED);
    }

    // URL: http://localhost:8080/api/recruitment/applications/{id}/status?status=INTERVIEWING
    @PutMapping("/applications/{id}/status")
    public ResponseEntity<JobApplication> updateApplicationStatus(
            @PathVariable Long id,
            @RequestParam JobApplication.ApplicationStatus status) {
        
        JobApplication updatedApplication = recruitmentService.updateApplicationStatus(id, status);
        return ResponseEntity.ok(updatedApplication);
    }

    // URL: http://localhost:8080/api/recruitment/jobs/{jobId}/applications
    @GetMapping("/jobs/{jobId}/applications")
    public ResponseEntity<List<JobApplication>> getApplicationsForJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(recruitmentService.getApplicationsForJob(jobId));
    }
}