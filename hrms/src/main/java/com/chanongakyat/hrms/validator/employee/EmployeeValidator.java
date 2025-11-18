package com.chanongakyat.hrms.validator.employee;

import com.chanongakyat.hrms.dto.employee.request.EmployeeRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class EmployeeValidator {

    public void validateRequest(EmployeeRequest request) {
        if (!StringUtils.hasText(request.getFirstName()) ||
                !StringUtils.hasText(request.getLastName()) ||
                !StringUtils.hasText(request.getPosition()) ||
                request.getDepartmentId() == null) {

            throw new IllegalArgumentException("All fields must be provided and non-empty");
        }
    }

}