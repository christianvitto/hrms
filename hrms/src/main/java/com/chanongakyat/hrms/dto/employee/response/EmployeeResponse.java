package com.chanongakyat.hrms.dto.employee.response;

import com.chanongakyat.hrms.dto.department.response.DepartmentResponse;
import com.chanongakyat.hrms.entity.Department;
import com.chanongakyat.hrms.enums.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    private EmployeeStatus status;
    private DepartmentResponse department;
}