package com.peoplefirst.hrms.module.employee.repository;

import com.peoplefirst.hrms.module.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);
    List<Employee> findByDepartment(String department);
    Page<Employee> findByStatus(Employee.EmployeeStatus status, Pageable pageable);
    List<Employee> findByStatus(Employee.EmployeeStatus status);
}