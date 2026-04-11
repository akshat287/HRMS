package com.peoplefirst.hrms.module.employee.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class EmployeeRequestDTO {
    // We pass the User ID so we can link this profile to an existing login
    private Long userId; 
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate hireDate;
    private String jobTitle;
    private String department;
    private BigDecimal baseSalary;
}