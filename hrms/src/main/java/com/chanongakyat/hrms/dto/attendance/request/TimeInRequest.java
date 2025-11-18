package com.chanongakyat.hrms.dto.attendance.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeInRequest {
    @NotNull(message = "Employee ID is required.")
    private Long employeeId;
}
