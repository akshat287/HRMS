package com.peoplefirst.hrms.module.recruitment.service;

import com.peoplefirst.hrms.module.recruitment.dto.*;
import com.peoplefirst.hrms.module.recruitment.entity.*;
import java.util.List;

public interface RecruitmentService {
    JobPosting createJobPosting(JobPostingDTO dto);
    List<JobPosting> getOpenJobs();
    Candidate registerCandidate(CandidateDTO dto);
    JobApplication applyForJob(JobApplicationDTO dto);
    JobApplication updateApplicationStatus(Long applicationId, JobApplication.ApplicationStatus status);
    List<JobApplication> getApplicationsForJob(Long jobId);
}