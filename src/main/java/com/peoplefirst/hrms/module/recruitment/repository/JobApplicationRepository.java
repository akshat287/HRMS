package com.peoplefirst.hrms.module.recruitment.repository;

import com.peoplefirst.hrms.module.recruitment.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByJobPosting_JobId(Long jobId);
}