package com.chanongakyat.hrms.controller;

import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationDeleteRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationResponse;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationUpdateResponse;
import com.chanongakyat.hrms.services.EmployeeLeaveAllocationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/employee-leave-allocations")
public class EmployeeLeaveAllocationController {

    private final EmployeeLeaveAllocationService employeeLeaveAllocationService;

    @GetMapping
    public List<EmployeeLeaveAllocationResponse> getAllEmployeeLeaveAllocation() {
        return employeeLeaveAllocationService.getAllEmployeeLeaveAllocation();
    }

    @GetMapping("/{id}")
    public EmployeeLeaveAllocationResponse getEmployeeLeaveAllocationResponse(@PathVariable Long id) {
        return employeeLeaveAllocationService.getEmployeeLeaveAllocation(id);
    }

    @PostMapping
    public ResponseEntity<EmployeeLeaveAllocationResponse> createEmployeeLeaveAllocation(@Valid @RequestBody EmployeeLeaveAllocationRequest request) {
        return new ResponseEntity<>(employeeLeaveAllocationService.createEmployeeLeaveAllocation(request), HttpStatus.CREATED);
    }

    @PostMapping("/massCreate")
    public ResponseEntity<List<EmployeeLeaveAllocationResponse>> createEmployeeLeaveAllocations(@Valid @RequestBody List<EmployeeLeaveAllocationRequest> requests) {
        return new ResponseEntity<>(employeeLeaveAllocationService.createEmployeeLeaveAllocations(requests), HttpStatus.CREATED);
    }

    @PatchMapping
    public ResponseEntity<EmployeeLeaveAllocationUpdateResponse> updateEmployeeLeaveAllocation(@Valid @RequestBody EmployeeLeaveAllocationUpdateRequest request) {
        return new ResponseEntity<>(employeeLeaveAllocationService.updateEmployeeLeaveAllocation(request), HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteEmployeeLeaveAllocation(@Valid @RequestBody EmployeeLeaveAllocationDeleteRequest request) {
        employeeLeaveAllocationService.deleteEmployeeLeaveAllocation(request);
        return ResponseEntity.noContent().build();
    }

}
