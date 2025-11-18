package com.chanongakyat.hrms.controller;

import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveApprovalRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveApprovalResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveUpdateResponse;
import com.chanongakyat.hrms.services.EmployeeLeaveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee-leaves")
public class EmployeeLeaveController {

    private final EmployeeLeaveService employeeLeaveService;

    @GetMapping
    public List<EmployeeLeaveResponse> getEmployeeLeaves() {
        return employeeLeaveService.getEmployeeLeaves();
    }

    @GetMapping("/{id}")
    public EmployeeLeaveResponse getEmployeeLeave(@PathVariable Long id) {
        return employeeLeaveService.getEmployeeLeave(id);
    }

    @PostMapping
    public ResponseEntity<EmployeeLeaveResponse> createEmployeeLeave(@Valid @RequestBody EmployeeLeaveRequest request) {
        return new ResponseEntity<>(employeeLeaveService.createEmployeeLeave(request), HttpStatus.CREATED);
    }

    @PostMapping("/massCreate")
    public ResponseEntity<List<EmployeeLeaveResponse>> createEmployeeLeaves(@Valid @RequestBody List<EmployeeLeaveRequest> requests) {
        return new ResponseEntity<>(employeeLeaveService.createEmployeeLeaves(requests), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeLeaveUpdateResponse> updateEmployeeLeave(@PathVariable Long id, @Valid @RequestBody EmployeeLeaveUpdateRequest request) {
        return new ResponseEntity<>(employeeLeaveService.updateEmployeeLeave(id, request), HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<EmployeeLeaveApprovalResponse> updateLeaveStatus(@PathVariable Long id, @Valid @RequestBody EmployeeLeaveApprovalRequest request) {
        return new ResponseEntity<>(employeeLeaveService.updateLeaveStatus(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeLeave(@PathVariable Long id) {
        employeeLeaveService.deleteEmployeeLeave(id);
        return ResponseEntity.noContent().build();
    }

}
