package com.peoplefirst.hrms.module.recruitment.service.impl;

import com.peoplefirst.hrms.module.core.exception.ResourceNotFoundException;
import com.peoplefirst.hrms.module.recruitment.dto.*;
import com.peoplefirst.hrms.module.recruitment.entity.*;
import com.peoplefirst.hrms.module.recruitment.repository.*;
import com.peoplefirst.hrms.module.recruitment.service.RecruitmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecruitmentServiceImpl implements RecruitmentService {

    private final JobPostingRepository jobPostingRepository;
    private final CandidateRepository candidateRepository;
    private final JobApplicationRepository jobApplicationRepository;

    @Override
    public JobPosting createJobPosting(JobPostingDTO dto) {
        JobPosting job = new JobPosting();
        job.setTitle(dto.getTitle());
        job.setDepartment(dto.getDepartment());
        job.setDescription(dto.getDescription());
        job.setStatus(JobPosting.JobStatus.OPEN);
        return jobPostingRepository.save(job);
    }

    @Override
    public List<JobPosting> getOpenJobs() {
        return jobPostingRepository.findByStatus(JobPosting.JobStatus.OPEN);
    }

    @Override
    public Candidate registerCandidate(CandidateDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setFirstName(dto.getFirstName());
        candidate.setLastName(dto.getLastName());
        candidate.setEmail(dto.getEmail());
        candidate.setPhoneNumber(dto.getPhoneNumber());
        candidate.setResumeLink(dto.getResumeLink());
        return candidateRepository.save(candidate);
    }

    @Override
    public JobApplication applyForJob(JobApplicationDTO dto) {
        JobPosting job = jobPostingRepository.findById(dto.getJobId())
                .orElseThrow(() -> new RuntimeException("Job not found!"));
        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate not found!"));

        JobApplication application = new JobApplication();
        application.setJobPosting(job);
        application.setCandidate(candidate);
        application.setStatus(JobApplication.ApplicationStatus.APPLIED);
        return jobApplicationRepository.save(application);
    }

    @Override
    public JobApplication updateApplicationStatus(Long applicationId, JobApplication.ApplicationStatus status) {
        JobApplication application = jobApplicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found!"));

        application.setStatus(status);
        return jobApplicationRepository.save(application);
    }
    

    @Override
    public List<JobApplication> getApplicationsForJob(Long jobId) {
        // Verify the job actually exists first
        jobPostingRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found!"));
                
        return jobApplicationRepository.findByJobPosting_JobId(jobId);

}
}