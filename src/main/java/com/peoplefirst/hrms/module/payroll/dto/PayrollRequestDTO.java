package com.peoplefirst.hrms.module.payroll.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PayrollRequestDTO {
    private Long employeeId;
    private LocalDate payPeriodStart;
    private LocalDate payPeriodEnd;
    private BigDecimal bonuses;
    private BigDecimal deductions;
}