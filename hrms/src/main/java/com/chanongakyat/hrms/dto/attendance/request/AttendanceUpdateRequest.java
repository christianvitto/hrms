package com.chanongakyat.hrms.dto.attendance.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceUpdateRequest {

    @NotNull(message = "Employee ID is required.")
    private Long employeeId;

    private ZonedDateTime timeIn;

    private ZonedDateTime timeOut;

}
