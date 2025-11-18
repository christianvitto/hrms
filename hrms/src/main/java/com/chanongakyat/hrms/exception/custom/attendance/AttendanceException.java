package com.chanongakyat.hrms.exception.custom.attendance;

public class AttendanceException extends RuntimeException {
    public AttendanceException(String message) {
        super(message);
    }

    public AttendanceException(String message, Throwable cause) {
        super(message, cause);
    }

    public AttendanceException(Throwable cause) {
        super(cause);
    }

    public AttendanceException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public AttendanceException() {
    }
}
