package com.peoplefirst.hrms.module.leave.dto;

import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import lombok.Data;
import java.time.LocalDate;

@Data
public class LeaveRequestDTO {
    private Long employeeId;
    private LeaveRequest.LeaveType leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private String reason;
}