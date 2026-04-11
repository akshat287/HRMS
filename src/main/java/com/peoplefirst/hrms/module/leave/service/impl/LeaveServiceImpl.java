package com.peoplefirst.hrms.module.leave.service.impl;

import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.entity.Employee.EmployeeStatus;
import com.peoplefirst.hrms.module.employee.repository.EmployeeRepository;
import com.peoplefirst.hrms.module.leave.dto.LeaveRequestDTO;
import com.peoplefirst.hrms.module.leave.entity.LeaveBalance;
import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import com.peoplefirst.hrms.module.leave.repository.LeaveRequestRepository;
import com.peoplefirst.hrms.module.leave.service.LeaveService;
import com.peoplefirst.hrms.module.leave.repository.LeaveBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    // @Override
    // public LeaveRequest submitLeaveRequest(LeaveRequestDTO dto) {
    //     Employee employee = employeeRepository.findById(dto.getEmployeeId())
    //             .orElseThrow(() -> new RuntimeException("Employee not found!"));

    //     LeaveRequest request = new LeaveRequest();
    //     request.setEmployee(employee);
    //     request.setLeaveType(dto.getLeaveType());
    //     request.setStartDate(dto.getStartDate());
    //     request.setEndDate(dto.getEndDate());
    //     request.setReason(dto.getReason());
    //     request.setStatus(LeaveRequest.LeaveStatus.PENDING); // Always starts as pending

    //     return leaveRequestRepository.save(request);
    // }

    // @Override
    // public LeaveRequest processLeaveApproval(Long leaveId, Long managerId, LeaveRequest.LeaveStatus newStatus) {
    //     LeaveRequest request = leaveRequestRepository.findById(leaveId)
    //             .orElseThrow(() -> new RuntimeException("Leave request not found!"));

    //     Employee manager = employeeRepository.findById(managerId)
    //             .orElseThrow(() -> new RuntimeException("Manager not found!"));

    //     request.setStatus(newStatus);
    //     request.setApprovedBy(manager);

    //     return leaveRequestRepository.save(request);
    // }


    private final LeaveBalanceRepository leaveBalanceRepository; 

    @Override
    public LeaveRequest submitLeaveRequest(LeaveRequestDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found!"));

        if(EmployeeStatus.TERMINATED.equals(employee.getStatus())){
                throw new IllegalStateException("Employee is terminated");
            }

        // 1. Calculate how many days they are asking for
        long daysRequested = ChronoUnit.DAYS.between(dto.getStartDate(), dto.getEndDate()) + 1;

        // 2. Fetch their balance for this specific leave type
        LeaveBalance balance = leaveBalanceRepository.findByEmployee_EmployeeIdAndLeaveType(dto.getEmployeeId(), dto.getLeaveType())
                .orElseThrow(() -> new IllegalArgumentException("No leave balance record found for this type!"));

        // 3. Check if they have enough days left!
        int daysAvailable = balance.getAllocatedDays() - balance.getUsedDays();
        if (daysRequested > daysAvailable) {
            throw new IllegalArgumentException("Insufficient leave balance! You requested " + daysRequested + " days, but only have " + daysAvailable + " days available.");
        }

        LeaveRequest request = new LeaveRequest();
        request.setEmployee(employee);
        request.setLeaveType(dto.getLeaveType());
        request.setStartDate(dto.getStartDate());
        request.setEndDate(dto.getEndDate());
        request.setReason(dto.getReason());
        request.setStatus(LeaveRequest.LeaveStatus.PENDING);

        return leaveRequestRepository.save(request);
    }

    @Override
    public LeaveRequest processLeaveApproval(Long leaveId, Long managerId, LeaveRequest.LeaveStatus newStatus) {
        LeaveRequest request = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave request not found!"));

        Employee manager = employeeRepository.findById(managerId)
                .orElseThrow(() -> new RuntimeException("Manager not found!"));

        request.setStatus(newStatus);
        request.setApprovedBy(manager);

        // 🚨 NEW LOGIC: If APPROVED, actually deduct the days from their balance!
        if (newStatus == LeaveRequest.LeaveStatus.APPROVED) {
            long daysApproved = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;
            
            LeaveBalance balance = leaveBalanceRepository.findByEmployee_EmployeeIdAndLeaveType(
                    request.getEmployee().getEmployeeId(), request.getLeaveType()
            ).orElseThrow(() -> new RuntimeException("Balance record not found!"));
            
            balance.setUsedDays(balance.getUsedDays() + (int) daysApproved);
            leaveBalanceRepository.save(balance);
        }

        return leaveRequestRepository.save(request);
    }

    @Override
    public List<LeaveRequest> getEmployeeLeaves(Long employeeId) {
        return leaveRequestRepository.findByEmployee_EmployeeId(employeeId);
    }

    @Override
    public List<LeaveRequest> getPendingRequests() {
        return leaveRequestRepository.findByStatus(LeaveRequest.LeaveStatus.PENDING);
    }


    
}