package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationDeleteRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationResponse;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationUpdateResponse;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeaveAllocation;
import com.chanongakyat.hrms.entity.LeaveType;

import java.util.List;

public interface EmployeeLeaveAllocationService {

    EmployeeLeaveAllocation getEmployeeLeaveAllocationEntityById(Long id);

    EmployeeLeaveAllocation updateEntity(EmployeeLeaveAllocation leaveAllocation);

    EmployeeLeaveAllocation getEntityByEmployeeAndLeaveType(Employee employee, LeaveType leaveType);

    List<EmployeeLeaveAllocationResponse> getAllEmployeeLeaveAllocation();

    EmployeeLeaveAllocationResponse getEmployeeLeaveAllocation(Long id);

    EmployeeLeaveAllocationResponse createEmployeeLeaveAllocation(EmployeeLeaveAllocationRequest request);

    List<EmployeeLeaveAllocationResponse> createEmployeeLeaveAllocations(List<EmployeeLeaveAllocationRequest> requests);

    EmployeeLeaveAllocationUpdateResponse updateEmployeeLeaveAllocation(EmployeeLeaveAllocationUpdateRequest request);

    void deleteEmployeeLeaveAllocation(EmployeeLeaveAllocationDeleteRequest request);

}
