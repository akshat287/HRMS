package com.peoplefirst.hrms.module.payroll.service.impl;

import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.repository.EmployeeRepository;
import com.peoplefirst.hrms.module.payroll.dto.PayrollRequestDTO;
import com.peoplefirst.hrms.module.payroll.entity.Payroll;
import com.peoplefirst.hrms.module.payroll.repository.PayrollRepository;
import com.peoplefirst.hrms.module.payroll.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

    private final PayrollRepository payrollRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public Payroll processPayroll(PayrollRequestDTO dto) {
        // 1. Fetch the employee to get their base salary
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() -> new RuntimeException("Employee not found!"));

        BigDecimal base = employee.getBaseSalary();
        
        // Handle null values safely
        BigDecimal bonus = dto.getBonuses() != null ? dto.getBonuses() : BigDecimal.ZERO;
        BigDecimal deduction = dto.getDeductions() != null ? dto.getDeductions() : BigDecimal.ZERO;

        // 2. The Math: (Base + Bonus) - Deductions
        BigDecimal taxableIncome = base.add(bonus).subtract(deduction);
        
        // 3. Simple 20% tax calculation for the MVP
        BigDecimal taxAmount = taxableIncome.multiply(new BigDecimal("0.20"));
        BigDecimal netPay = taxableIncome.subtract(taxAmount);

        // 4. Create and save the Payroll record
        Payroll payroll = new Payroll();
        payroll.setEmployee(employee);
        payroll.setPayPeriodStart(dto.getPayPeriodStart());
        payroll.setPayPeriodEnd(dto.getPayPeriodEnd());
        payroll.setBasePay(base);
        payroll.setBonuses(bonus);
        payroll.setDeductions(deduction);
        payroll.setTaxAmount(taxAmount);
        payroll.setNetPay(netPay);
        payroll.setPaymentDate(LocalDate.now());
        payroll.setStatus(Payroll.PayrollStatus.PROCESSED);

        return payrollRepository.save(payroll);
    }

    @Override
    public List<Payroll> getPayrollHistory(Long employeeId) {
        return payrollRepository.findByEmployee_EmployeeId(employeeId);
    }
}