package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.employee.request.EmployeeRequest;
import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.employee.response.EmployeeStatusResponse;
import com.chanongakyat.hrms.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee getEmployeeEntityById(Long id);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse getEmployeeById(Long id);

    EmployeeResponse createEmployee(EmployeeRequest request);

    List<EmployeeResponse> createEmployees(List<EmployeeRequest> requests);

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    void deleteEmployee(Long id);

    List<EmployeeStatusResponse> getEmployeeStatuses();

}
