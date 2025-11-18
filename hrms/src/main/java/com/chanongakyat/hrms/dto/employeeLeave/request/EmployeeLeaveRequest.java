package com.chanongakyat.hrms.dto.employeeLeave.request;

import com.chanongakyat.hrms.enums.LeaveStatus;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeLeaveRequest {

    @NotNull(message = "Employee id is required.")
    private Long employeeId;

    @NotNull(message = "Leave type id is required.")
    private Long leaveTypeId;

    @NotNull(message = "Start date is required.")
    @FutureOrPresent(message = "Start date cannot be in the past.")
    private LocalDate startDate;

    @NotNull(message = "End date is required.")
    @Future(message = "End date must be in the future.")
    private LocalDate endDate;

    @NotNull(message = "Filed date is required.")
    private LocalDate filedDate;

    private LeaveStatus status;

    private String reason;
}