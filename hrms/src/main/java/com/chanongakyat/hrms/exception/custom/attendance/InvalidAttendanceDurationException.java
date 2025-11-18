package com.chanongakyat.hrms.exception.custom.attendance;

public class InvalidAttendanceDurationException extends AttendanceException {
    public InvalidAttendanceDurationException() {
        super("Duration between time in and time out is invalid.");
    }

    public InvalidAttendanceDurationException(String message) {
        super(message);
    }

    public InvalidAttendanceDurationException(String message, Throwable cause) {
        super(message, cause);
    }

    public InvalidAttendanceDurationException(Throwable cause) {
        super(cause);
    }

    public InvalidAttendanceDurationException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
