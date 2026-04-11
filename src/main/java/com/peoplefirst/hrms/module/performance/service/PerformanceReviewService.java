package com.peoplefirst.hrms.module.performance.service;

import com.peoplefirst.hrms.module.performance.dto.PerformanceReviewDTO;
import com.peoplefirst.hrms.module.performance.entity.PerformanceReview;
import java.util.List;

public interface PerformanceReviewService {
    PerformanceReview submitReview(PerformanceReviewDTO dto);
    List<PerformanceReview> getEmployeeReviews(Long employeeId);
}