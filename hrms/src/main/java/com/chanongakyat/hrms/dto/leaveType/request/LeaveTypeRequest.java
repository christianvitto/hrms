package com.chanongakyat.hrms.dto.leaveType.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LeaveTypeRequest {
    private Long id;

    @NotNull(message = "Leave type description is required")
    private String name;
}
