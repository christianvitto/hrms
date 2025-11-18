package com.chanongakyat.hrms.controller;

import com.chanongakyat.hrms.dto.leaveType.request.LeaveTypeRequest;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.services.LeaveTypeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/leave-types")
public class LeaveTypeController {

    private final LeaveTypeService leaveTypeService;

    @GetMapping
    public List<LeaveTypeResponse> getLeaveTypes() {
        return leaveTypeService.getLeaveTypes();
    }

    @GetMapping("/{id}")
    public LeaveTypeResponse getLeaveType(@PathVariable Long id) {
        return leaveTypeService.getLeaveType(id);
    }

    @PostMapping
    public ResponseEntity<LeaveTypeResponse> createLeaveType(@Valid @RequestBody LeaveTypeRequest request) {
        return new ResponseEntity<>(leaveTypeService.createLeaveType(request), HttpStatus.CREATED);
    }

    @PostMapping("/massCreate")
    public ResponseEntity<List<LeaveTypeResponse>> createLeaveTypes(@Valid @RequestBody List<LeaveTypeRequest> requests) {
        return new ResponseEntity<>(leaveTypeService.createLeaveTypes(requests), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<LeaveTypeResponse> updateLeaveType(@PathVariable Long id, @Valid @RequestBody LeaveTypeRequest request) {
        return new ResponseEntity<>(leaveTypeService.updateLeaveType(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaveType(@PathVariable Long id) {
        leaveTypeService.deleteLeaveType(id);
        return ResponseEntity.noContent().build();
    }

}
