package com.peoplefirst.hrms.module.payroll.repository;

import com.peoplefirst.hrms.module.payroll.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll, Long> {
    List<Payroll> findByEmployee_EmployeeId(Long employeeId);
}