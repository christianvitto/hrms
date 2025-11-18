package com.chanongakyat.hrms.dto.employeeLeave.response;

import com.chanongakyat.hrms.enums.LeaveStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveApprovalResponse {
    private LeaveStatus status;
}
