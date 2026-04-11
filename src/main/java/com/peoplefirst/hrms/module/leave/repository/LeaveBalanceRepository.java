package com.peoplefirst.hrms.module.leave.repository;

import com.peoplefirst.hrms.module.leave.entity.LeaveBalance;
import com.peoplefirst.hrms.module.leave.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {
    Optional<LeaveBalance> findByEmployee_EmployeeIdAndLeaveType(Long employeeId, LeaveRequest.LeaveType leaveType);
    List<LeaveBalance> findByEmployee_EmployeeId(Long employeeId);
}