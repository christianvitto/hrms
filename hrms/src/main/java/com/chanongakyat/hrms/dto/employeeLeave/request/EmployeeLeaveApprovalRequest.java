package com.chanongakyat.hrms.dto.employeeLeave.request;

import com.chanongakyat.hrms.enums.LeaveStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveApprovalRequest {

    @NotNull(message = "Status is required")
    private LeaveStatus status;

}
