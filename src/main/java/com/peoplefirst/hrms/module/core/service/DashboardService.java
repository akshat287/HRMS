package com.peoplefirst.hrms.module.core.service;

import com.peoplefirst.hrms.module.core.dto.DashboardSummaryDTO;
import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.repository.EmployeeRepository;
import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import com.peoplefirst.hrms.module.leave.repository.LeaveRequestRepository;
import com.peoplefirst.hrms.module.recruitment.entity.JobPosting;
import com.peoplefirst.hrms.module.recruitment.repository.JobPostingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final JobPostingRepository jobPostingRepository;

    public DashboardSummaryDTO getSummaryMetrics() {
        DashboardSummaryDTO dto = new DashboardSummaryDTO();
        
        // Count the sizes of our existing lists!
        dto.setTotalActiveEmployees(employeeRepository.findByStatus(Employee.EmployeeStatus.ACTIVE).size());
        dto.setPendingLeaveRequests(leaveRequestRepository.findByStatus(LeaveRequest.LeaveStatus.PENDING).size());
        dto.setOpenJobPostings(jobPostingRepository.findByStatus(JobPosting.JobStatus.OPEN).size());
        
        return dto;
    }
}