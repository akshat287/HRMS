package com.peoplefirst.hrms.module.employee.controller;

import com.peoplefirst.hrms.module.employee.dto.EmployeeRequestDTO;
import com.peoplefirst.hrms.module.employee.entity.Employee;
import com.peoplefirst.hrms.module.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // POST: http://localhost:8080/api/employees
    @PostMapping
    public ResponseEntity<Employee> hireEmployee(@RequestBody EmployeeRequestDTO dto) {
        Employee newEmployee = employeeService.hireNewEmployee(dto);
        return new ResponseEntity<>(newEmployee, HttpStatus.CREATED);
    }

    // GET: http://localhost:8080/api/employees/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    // GET: http://localhost:8080/api/employees
    // @GetMapping
    // public ResponseEntity<List<Employee>> getAllActiveEmployees() {
    //     List<Employee> employees = employeeService.getAllActiveEmployees();
    //     return ResponseEntity.ok(employees);
    //}

    @GetMapping
    public ResponseEntity<Page<Employee>> getAllActiveEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "employeeId") String sortBy
    ) {
        return ResponseEntity.ok(employeeService.getAllActiveEmployees(page, size, sortBy));
    }

    // PUT: http://localhost:8080/api/employees/update/{id}
    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id, 
            @RequestBody EmployeeRequestDTO dto) {
        Employee updatedEmployee = employeeService.updateEmployee(id, dto);
        return ResponseEntity.ok(updatedEmployee);
    }

    // PUT: http://localhost:8080/api/employees/{id}/terminate
    @PutMapping("/{id}/terminate")
    public ResponseEntity<String> terminateEmployee(@PathVariable Long id) {
        employeeService.terminateEmployee(id);
        return ResponseEntity.ok("Employee terminated successfully. Data retained for compliance.");
    }
}