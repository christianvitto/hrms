package com.chanongakyat.hrms.exception.custom.attendance;

public class AttendanceAlreadyOpenException extends AttendanceException {
    public AttendanceAlreadyOpenException() {
        super("Attendance is already open for this employee.");
    }

    public AttendanceAlreadyOpenException(String message) {
        super(message);
    }

    public AttendanceAlreadyOpenException(String message, Throwable cause) {
        super(message, cause);
    }

    public AttendanceAlreadyOpenException(Throwable cause) {
        super(cause);
    }

    public AttendanceAlreadyOpenException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
