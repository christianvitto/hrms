package com.chanongakyat.hrms.dto.employeeLeave.response;

import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.enums.LeaveStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveUpdateResponse {
    private Long id;
    private EmployeeResponse employee;
    private LeaveTypeResponse leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate filedDate;
    private LeaveStatus status;
    private String reason;
}
