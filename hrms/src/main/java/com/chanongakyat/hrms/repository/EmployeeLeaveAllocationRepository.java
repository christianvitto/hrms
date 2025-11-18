package com.chanongakyat.hrms.repository;

import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeaveAllocation;
import com.chanongakyat.hrms.entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeLeaveAllocationRepository extends JpaRepository<EmployeeLeaveAllocation, Long> {

    Optional<EmployeeLeaveAllocation> findByEmployeeAndLeaveType(Employee employee, LeaveType leave);

    boolean existsByEmployeeAndLeaveType(Employee employee, LeaveType leaveType);

}
