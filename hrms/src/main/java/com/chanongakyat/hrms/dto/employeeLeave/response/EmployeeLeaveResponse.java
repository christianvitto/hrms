package com.chanongakyat.hrms.dto.employeeLeave.response;

import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.enums.LeaveStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveResponse {
    private Long id;
    private EmployeeResponse employee;
    private LeaveTypeResponse leaveType;

    @JsonFormat(pattern = "MMMM dd, yyyy")
    private LocalDate startDate;

    @JsonFormat(pattern = "MMMM dd, yyyy")
    private LocalDate endDate;

    @JsonFormat(pattern = "MMMM dd, yyyy")
    private LocalDate filedDate;
    private LeaveStatus status;
    private String reason;
}
