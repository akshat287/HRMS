package com.peoplefirst.hrms.module.payroll.service;

import com.peoplefirst.hrms.module.payroll.dto.PayrollRequestDTO;
import com.peoplefirst.hrms.module.payroll.entity.Payroll;
import java.util.List;

public interface PayrollService {
    Payroll processPayroll(PayrollRequestDTO dto);
    List<Payroll> getPayrollHistory(Long employeeId);
}