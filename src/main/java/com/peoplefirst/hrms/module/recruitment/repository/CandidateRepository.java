package com.peoplefirst.hrms.module.recruitment.repository;

import com.peoplefirst.hrms.module.recruitment.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
}