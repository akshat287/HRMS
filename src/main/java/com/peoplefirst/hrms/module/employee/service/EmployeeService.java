package com.peoplefirst.hrms.module.employee.service;

import com.peoplefirst.hrms.module.employee.dto.EmployeeRequestDTO;
import com.peoplefirst.hrms.module.employee.entity.Employee;
import java.util.List;

import org.springframework.data.domain.Page;

public interface EmployeeService {

    Employee hireNewEmployee(EmployeeRequestDTO dto);

    Employee getEmployeeById(Long id);

    List<Employee> getAllActiveEmployees();

    Employee updateEmployee(Long id, EmployeeRequestDTO dto);

    Page<Employee> getAllActiveEmployees(int page, int size, String sortBy);
    
    void terminateEmployee(Long id);
}