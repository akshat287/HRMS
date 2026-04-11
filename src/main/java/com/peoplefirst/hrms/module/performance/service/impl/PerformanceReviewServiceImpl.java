package com.peoplefirst.hrms.module.performance.service.impl;

import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.repository.EmployeeRepository;
import com.peoplefirst.hrms.module.performance.dto.PerformanceReviewDTO;
import com.peoplefirst.hrms.module.performance.entity.PerformanceReview;
import com.peoplefirst.hrms.module.performance.repository.PerformanceReviewRepository;
import com.peoplefirst.hrms.module.performance.service.PerformanceReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PerformanceReviewServiceImpl implements PerformanceReviewService {

    private final PerformanceReviewRepository reviewRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public PerformanceReview submitReview(PerformanceReviewDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found!"));

        Employee reviewer = employeeRepository.findById(dto.getReviewerId())
                .orElseThrow(() -> new RuntimeException("Reviewer not found!"));

        // Basic validation
        if (dto.getRating() < 1 || dto.getRating() > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5.");
        }

        PerformanceReview review = new PerformanceReview();
        review.setEmployee(employee);
        review.setReviewer(reviewer);
        review.setReviewDate(dto.getReviewDate());
        review.setRating(dto.getRating());
        review.setFeedback(dto.getFeedback());
        review.setGoalsSet(dto.getGoalsSet());

        return reviewRepository.save(review);
    }

    @Override
    public List<PerformanceReview> getEmployeeReviews(Long employeeId) {
        return reviewRepository.findByEmployee_EmployeeId(employeeId);
    }
}