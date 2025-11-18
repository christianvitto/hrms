package com.chanongakyat.hrms.validator.employeeLeave;

import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveApprovalRequest;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeave;
import com.chanongakyat.hrms.enums.EmployeeStatus;
import com.chanongakyat.hrms.enums.LeaveStatus;
import com.chanongakyat.hrms.exception.custom.employee.EmployeeTerminatedException;
import org.springframework.stereotype.Component;

@Component
public class EmployeeLeaveValidator {

    public void validateApprovalRequest(EmployeeLeave employeeLeave, EmployeeLeaveApprovalRequest request) {
        if (employeeLeave.getStatus() != LeaveStatus.PENDING) {
            throw new IllegalArgumentException("Cannot approve leave that is not pending");
        }

        validateStatus(request);

        if (request.getStatus() != LeaveStatus.APPROVED && request.getStatus() != LeaveStatus.REJECTED) {
            throw new IllegalArgumentException("Invalid status for approval. Must be APPROVED or REJECTED");
        }

        if (employeeLeave.getReason() == null || employeeLeave.getReason().isEmpty()) {
            throw new IllegalArgumentException("Leave reason cannot be empty");
        }
    }

    public void validateCancelRequest(EmployeeLeave employeeLeave, EmployeeLeaveApprovalRequest request) {
        validateStatus(request);

        if (employeeLeave.getStatus() != LeaveStatus.APPROVED) {
            throw new IllegalArgumentException("Leave must be approved to be cancelled");
        }
    }

    private void validateStatus(EmployeeLeaveApprovalRequest request) {
        if (request.getStatus() == null) {
            throw new IllegalArgumentException("Status must be provided for approval");
        }
    }

    public void validateLeaveDeduction(int availableLeaves, int leaveDeductions) {
        if (availableLeaves <= 0) {
            throw new IllegalArgumentException("No available leaves.");
        }

        if (leaveDeductions > availableLeaves) {
            throw new IllegalArgumentException("Leave deductions exceed available leaves.");
        }
    }

    public void validateEmployeeStatus(Employee employee) {
        if (employee.getStatus() == EmployeeStatus.TERMINATED) {
            throw new EmployeeTerminatedException("Employee is terminated. Cannot create or update leaves.");
        }
    }

}
