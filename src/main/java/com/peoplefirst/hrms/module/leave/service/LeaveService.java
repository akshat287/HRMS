package com.peoplefirst.hrms.module.leave.service;

import com.peoplefirst.hrms.module.leave.dto.LeaveRequestDTO;
import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import java.util.List;

public interface LeaveService {
    LeaveRequest submitLeaveRequest(LeaveRequestDTO dto);
    LeaveRequest processLeaveApproval(Long leaveId, Long managerId, LeaveRequest.LeaveStatus newStatus);
    List<LeaveRequest> getEmployeeLeaves(Long employeeId);
    List<LeaveRequest> getPendingRequests();
    
}