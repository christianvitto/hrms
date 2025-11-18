package com.chanongakyat.hrms.validator.department;

import com.chanongakyat.hrms.repository.DepartmentRepository;
import org.springframework.stereotype.Component;

@Component
public class DepartmentValidator {

    private final DepartmentRepository departmentRepository;

    public DepartmentValidator(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public void validateRequest(String name) {
        if (departmentRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Department with the same name already exists.");
        }
    }

}
