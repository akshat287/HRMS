package com.peoplefirst.hrms.module.leave.controller;

import com.peoplefirst.hrms.module.leave.dto.LeaveRequestDTO;
import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import com.peoplefirst.hrms.module.leave.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    // POST: http://localhost:8080/api/leaves/apply
    @PostMapping("/apply")
    public ResponseEntity<LeaveRequest> applyForLeave(@RequestBody LeaveRequestDTO dto) {
        LeaveRequest request = leaveService.submitLeaveRequest(dto);
        return new ResponseEntity<>(request, HttpStatus.CREATED);
    }

    // PUT: http://localhost:8080/api/leaves/{leaveId}/process?managerId=1&status=APPROVED
    @PutMapping("/{leaveId}/process")
    public ResponseEntity<LeaveRequest> processRequest(
            @PathVariable Long leaveId,
            @RequestParam Long managerId,
            @RequestParam LeaveRequest.LeaveStatus status) {
        
        LeaveRequest processedRequest = leaveService.processLeaveApproval(leaveId, managerId, status);
        return ResponseEntity.ok(processedRequest);
    }

    // GET: http://localhost:8080/api/leaves/pending
    @GetMapping("/pending")
    public ResponseEntity<List<LeaveRequest>> getPendingRequests() {
        return ResponseEntity.ok(leaveService.getPendingRequests());
    }

    // URL: http://localhost:8080/api/leaves/employee/{employeeId}
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveRequest>> getEmployeeLeaveHistory(@PathVariable Long employeeId) {
        return ResponseEntity.ok(leaveService.getEmployeeLeaves(employeeId));
    }
}