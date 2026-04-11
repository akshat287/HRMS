package com.peoplefirst.hrms.module.payroll.controller;

import com.peoplefirst.hrms.module.payroll.dto.PayrollRequestDTO;
import com.peoplefirst.hrms.module.payroll.entity.Payroll;
import com.peoplefirst.hrms.module.payroll.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    // POST: http://localhost:8080/api/payroll/process
    @PreAuthorize("hasRole('HR')") 
    @PostMapping("/process")
    public ResponseEntity<Payroll> processPayroll(@RequestBody PayrollRequestDTO dto) {
        Payroll processedPayroll = payrollService.processPayroll(dto);
        return new ResponseEntity<>(processedPayroll, HttpStatus.CREATED);
    }

    // GET: http://localhost:8080/api/payroll/employee/{employeeId}
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<Payroll>> getPayrollHistory(@PathVariable Long employeeId) {
        return ResponseEntity.ok(payrollService.getPayrollHistory(employeeId));
    }
}