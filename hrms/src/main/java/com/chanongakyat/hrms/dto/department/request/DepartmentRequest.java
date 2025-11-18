package com.chanongakyat.hrms.dto.department.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DepartmentRequest {
    private Long id;

    @NotNull(message = "Department Name is required")
    private String name;
}
