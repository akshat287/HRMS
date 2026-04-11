package com.peoplefirst.hrms.module.employee.service.impl;

import com.peoplefirst.hrms.module.core.entity.User;
import com.peoplefirst.hrms.module.core.exception.ResourceNotFoundException;
import com.peoplefirst.hrms.module.core.repository.UserRepository;
import com.peoplefirst.hrms.module.employee.dto.EmployeeRequestDTO;
import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.repository.EmployeeRepository;
import com.peoplefirst.hrms.module.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor // Lombok creates a constructor for our repositories automatically
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;

    @Override
    public Employee hireNewEmployee(EmployeeRequestDTO dto) {
        // 1. Find the user account this profile belongs to
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User account not found!"));

        // 2. Map the DTO data over to our actual Database Entity
        Employee newEmployee = new Employee();
        newEmployee.setUser(user);
        newEmployee.setFirstName(dto.getFirstName());
        newEmployee.setLastName(dto.getLastName());
        newEmployee.setEmail(dto.getEmail());
        newEmployee.setPhoneNumber(dto.getPhoneNumber());
        newEmployee.setHireDate(dto.getHireDate());
        newEmployee.setJobTitle(dto.getJobTitle());
        newEmployee.setDepartment(dto.getDepartment());
        newEmployee.setBaseSalary(dto.getBaseSalary());
        newEmployee.setStatus(Employee.EmployeeStatus.ACTIVE);

        // 3. Save it to MySQL
        return employeeRepository.save(newEmployee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
         return employeeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
     }

    @Override
    public List<Employee> getAllActiveEmployees() {
        return employeeRepository.findByStatus(Employee.EmployeeStatus.ACTIVE);
    }

    @Override
    public Employee updateEmployee(Long id, EmployeeRequestDTO dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));

        // We update the changeable fields (Notice we DO NOT update the hireDate or userId here)
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhoneNumber(dto.getPhoneNumber());
        employee.setJobTitle(dto.getJobTitle());
        employee.setDepartment(dto.getDepartment());
        employee.setBaseSalary(dto.getBaseSalary());

        return employeeRepository.save(employee);
    }

    @Override
    public void terminateEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + id));
        
        // Instead of deleting the row, we just change the status
        employee.setStatus(Employee.EmployeeStatus.TERMINATED);
        employeeRepository.save(employee);
    }

    @Override
    public Page<Employee> getAllActiveEmployees(int page, int size, String sortBy) {
        // This creates the pagination and sorting instruction for the database
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        
        return employeeRepository.findByStatus(Employee.EmployeeStatus.ACTIVE, pageable);
    }
}