package com.peoplefirst.hrms.module.core.controller;

import com.peoplefirst.hrms.module.core.dto.DashboardSummaryDTO;
import com.peoplefirst.hrms.module.core.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    // 🚨 Only HR can view the analytics dashboard!
    @PreAuthorize("hasRole('HR')")
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryDTO> getSummary() {
        return ResponseEntity.ok(dashboardService.getSummaryMetrics());
    }
}