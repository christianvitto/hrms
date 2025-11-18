package com.chanongakyat.hrms.dto.attendance.response;

import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceResponse {

    private Long attendanceId;
    private EmployeeResponse employee;

    @JsonFormat(pattern = "MMMM dd. yyyy")
    private LocalDate date;

    @JsonFormat(pattern = "MMMM dd, yyyy HH:mm:ss a")
    private ZonedDateTime timeIn;

    @JsonFormat(pattern = "MMMM dd, yyyy HH:mm:ss a")
    private ZonedDateTime timeOut;

    private String duration;

}