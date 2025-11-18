package com.chanongakyat.hrms.controller;

import com.chanongakyat.hrms.dto.employee.request.EmployeeRequest;
import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.employee.response.EmployeeStatusResponse;
import com.chanongakyat.hrms.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public List<EmployeeResponse> getEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeResponse getEmployee(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PostMapping
    public ResponseEntity<EmployeeResponse> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        return new ResponseEntity<>(employeeService.createEmployee(request), HttpStatus.CREATED);
    }

    @PostMapping("/massCreate")
    public ResponseEntity<List<EmployeeResponse>> createEmployees(@Valid @RequestBody List<EmployeeRequest> request) {
        return new ResponseEntity<>(employeeService.createEmployees(request), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeResponse> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeRequest request) {
        return new ResponseEntity<>(employeeService.updateEmployee(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status")
    public List<EmployeeStatusResponse> statuses() {
        return employeeService.getEmployeeStatuses();
    }

}
