package com.chanongakyat.hrms.exception.custom.employee;

public class EmployeeTerminatedException extends RuntimeException {
    public EmployeeTerminatedException(String message) {
        super(message);
    }

    public EmployeeTerminatedException(String message, Throwable cause) {
        super(message, cause);
    }

    public EmployeeTerminatedException(Throwable cause) {
        super(cause);
    }

    public EmployeeTerminatedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public EmployeeTerminatedException() {
    }
}
