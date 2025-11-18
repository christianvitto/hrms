package com.chanongakyat.hrms.dto.employeeLeaveAllocation.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveAllocationUpdateRequest {

    @NotNull(message = "Employee id is required.")
    private Long employeeId;

    @NotNull(message = "Leave type id is required.")
    private Long leaveTypeId;

    @NotNull(message = "Leave credits is required.")
    @Positive(message = "Leave credits must be greater than zero.")
    private Integer leaveCredits;

}
