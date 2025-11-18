package com.chanongakyat.hrms.dto.employeeLeaveAllocation.response;

import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveAllocationUpdateResponse {
    private Long id;
    private EmployeeResponse employee;
    private LeaveTypeResponse leaveType;
    private Integer leaveCredits;
}
