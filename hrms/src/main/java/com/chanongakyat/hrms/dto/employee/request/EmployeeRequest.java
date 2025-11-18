package com.chanongakyat.hrms.dto.employee.request;

import com.chanongakyat.hrms.enums.EmployeeStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class EmployeeRequest {

    private Long id;

    private String username;

    @NotBlank(message = "First name is required.")
    private String firstName;

    @NotBlank(message = "Last name is required.")
    private String lastName;

    @NotBlank(message = "Email is required.")
    @Email(message = "Invalid email format.")
    private String email;

    @NotBlank(message = "Position is required.")
    private String position;


    private String password;

    @NotNull(message = "Employee status is required.")
    private EmployeeStatus status;

    @NotNull(message = "Department ID is required.")
    @Positive(message = "Department ID must be a positive number.")
    private Long departmentId;


    private Double basicSalary;
}
