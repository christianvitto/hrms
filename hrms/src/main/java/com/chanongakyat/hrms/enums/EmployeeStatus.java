package com.chanongakyat.hrms.enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum EmployeeStatus {
    PROBATIONARY("Probationary"),
    REGULAR("Regular"),
    TERMINATED("Terminated");

    private final String status;

    EmployeeStatus(String status) {
        this.status = status;
    }

    @JsonValue
    public String getStatus() {
        return status;
    }
}
