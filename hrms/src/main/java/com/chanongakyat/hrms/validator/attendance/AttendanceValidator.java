package com.chanongakyat.hrms.validator.attendance;

import com.chanongakyat.hrms.entity.Attendance;
import com.chanongakyat.hrms.exception.custom.attendance.AttendanceAlreadyClosedException;
import com.chanongakyat.hrms.exception.custom.attendance.InvalidAttendanceDurationException;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

@Component
public class AttendanceValidator {

    public void validateAttendanceUpdate(ZonedDateTime timeIn, ZonedDateTime timeOut) {
        if (timeIn == null && timeOut == null) {
            throw new IllegalArgumentException("Time in and time out cannot be empty");
        }

        if (timeIn != null && timeOut != null) {
            if (timeOut.isBefore(timeIn)) {
                throw new IllegalArgumentException("Time out cannot be before time in");
            }

            if (Duration.between(timeIn, timeOut).toHours() > 24) {
                throw new InvalidAttendanceDurationException("Duration between time in and time out cannot exceed 24 hours.");
            }
        }
    }

    public void validateTimeOut(Attendance attendance) {
        if (attendance.getTimeIn() == null) {
            throw new IllegalStateException("No time in record found");
        }

        if (attendance.getTimeOut() != null) {
            throw new AttendanceAlreadyClosedException("Already timed out");
        }

        Duration duration = Duration.between(attendance.getTimeIn(), LocalDateTime.now());
        if (duration.toHours() > 24) {
            throw new InvalidAttendanceDurationException("Duration between time in and time out cannot exceed 24 hours");
        }
    }

}
