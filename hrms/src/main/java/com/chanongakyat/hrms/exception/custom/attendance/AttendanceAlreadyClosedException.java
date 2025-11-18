package com.chanongakyat.hrms.exception.custom.attendance;

public class AttendanceAlreadyClosedException extends AttendanceException {
    public AttendanceAlreadyClosedException() {
        super("Attendance has already been closed.");
    }

    public AttendanceAlreadyClosedException(String message) {
        super(message);
    }

    public AttendanceAlreadyClosedException(String message, Throwable cause) {
        super(message, cause);
    }

    public AttendanceAlreadyClosedException(Throwable cause) {
        super(cause);
    }

    public AttendanceAlreadyClosedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
