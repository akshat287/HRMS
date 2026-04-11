package com.peoplefirst.hrms.module.performance.controller;

import com.peoplefirst.hrms.module.performance.dto.PerformanceReviewDTO;
import com.peoplefirst.hrms.module.performance.entity.PerformanceReview;
import com.peoplefirst.hrms.module.performance.service.PerformanceReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/performance")
@RequiredArgsConstructor
public class PerformanceReviewController {

    private final PerformanceReviewService reviewService;

    // POST: http://localhost:8080/api/performance/review
    @PostMapping("/review")
    public ResponseEntity<PerformanceReview> submitReview(@RequestBody PerformanceReviewDTO dto) {
        PerformanceReview review = reviewService.submitReview(dto);
        return new ResponseEntity<>(review, HttpStatus.CREATED);
    }

    // GET: http://localhost:8080/api/performance/employee/{employeeId}
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PerformanceReview>> getEmployeeReviews(@PathVariable Long employeeId) {
        return ResponseEntity.ok(reviewService.getEmployeeReviews(employeeId));
    }
}