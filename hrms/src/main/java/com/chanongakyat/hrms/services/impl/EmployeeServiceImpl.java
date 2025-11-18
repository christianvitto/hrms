package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.employee.request.EmployeeRequest;
import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.employee.response.EmployeeStatusResponse;
import com.chanongakyat.hrms.entity.Department;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.enums.EmployeeStatus;
import com.chanongakyat.hrms.mapper.EmployeeMapper;
import com.chanongakyat.hrms.repository.EmployeeRepository;
import com.chanongakyat.hrms.services.DepartmentService;
import com.chanongakyat.hrms.services.EmployeeService;
import com.chanongakyat.hrms.validator.employee.EmployeeValidator;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final EmployeeValidator employeeValidator;
    private final DepartmentService departmentService;

    @Override
    public Employee getEmployeeEntityById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee with id " + id + " not found!"));
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeMapper.toEmployeeResponseList(employeeRepository.findAll());
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        return employeeMapper.toEmployeeResponse(getEmployeeEntityById(id));
    }

    @Override
    @Transactional
    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee employee = employeeMapper.toEmployee(request);
        setEmployeeDepartment(employee, request.getDepartmentId());

        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toEmployeeResponse(savedEmployee);
    }

    @Override
    @Transactional
    public List<EmployeeResponse> createEmployees(List<EmployeeRequest> requests) {
        List<Employee> employeeList = requests.stream()
                .map(request -> {
                    Employee employee = employeeMapper.toEmployee(request);
                    setEmployeeDepartment(employee, request.getDepartmentId());

                    return employee;
                })
                .toList();

        List<Employee> savedEmployees = employeeRepository.saveAll(employeeList);
        return employeeMapper.toEmployeeResponseList(savedEmployees);
    }

    @Override
    @Transactional
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {
        employeeValidator.validateRequest(request);

        Employee employee = getEmployeeEntityById(id);
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setEmail(request.getEmail());
        employee.setPosition(request.getPosition());
        employee.setStatus(request.getStatus());
        employee.setBasicSalary(request.getBasicSalary());
        setEmployeeDepartment(employee, request.getDepartmentId());

        return employeeMapper.toEmployeeResponse(employee);
    }

    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = getEmployeeEntityById(id);
        employeeRepository.delete(employee);
    }

    @Override
    public List<EmployeeStatusResponse> getEmployeeStatuses() {
        return Arrays.stream(EmployeeStatus.values())
                .map(status -> new EmployeeStatusResponse(
                        status.name(),
                        status.getStatus()
                ))
                .toList();
    }

    private void setEmployeeDepartment(Employee employee, Long departmentId) {
        Department department = departmentService.getDepartmentEntityById(departmentId);
        employee.setDepartment(department);
    }
}
