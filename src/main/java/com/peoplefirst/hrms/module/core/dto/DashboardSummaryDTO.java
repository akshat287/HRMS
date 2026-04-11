package com.peoplefirst.hrms.module.core.dto;

import lombok.Data;

@Data
public class DashboardSummaryDTO {
    private int totalActiveEmployees;
    private int pendingLeaveRequests;
    private int openJobPostings;
}