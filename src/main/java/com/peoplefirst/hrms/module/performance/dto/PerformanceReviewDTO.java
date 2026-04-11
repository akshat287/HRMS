package com.peoplefirst.hrms.module.performance.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PerformanceReviewDTO {
    private Long employeeId;
    private Long reviewerId;
    private LocalDate reviewDate;
    private Integer rating;
    private String feedback;
    private String goalsSet;
}