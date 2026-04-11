package com.peoplefirst.hrms.module.leave.repository;

import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {
    // Find all leave requests for a specific employee
    List<LeaveRequest> findByEmployee_EmployeeId(Long employeeId);
    // Find all requests that are currently pending approval
    List<LeaveRequest> findByStatus(LeaveRequest.LeaveStatus status);
}