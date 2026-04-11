package com.peoplefirst.hrms.module.performance.repository;

import com.peoplefirst.hrms.module.performance.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {
    // Fetches all reviews belonging to a specific employee
    List<PerformanceReview> findByEmployee_EmployeeId(Long employeeId);
}