package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveApprovalRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveApprovalResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveUpdateResponse;
import com.chanongakyat.hrms.entity.EmployeeLeave;

import java.util.List;

public interface EmployeeLeaveService {

    EmployeeLeave getEmployeeLeaveEntityById(Long id);

    List<EmployeeLeaveResponse> getEmployeeLeaves();

    EmployeeLeaveResponse getEmployeeLeave(Long id);

    EmployeeLeaveResponse createEmployeeLeave(EmployeeLeaveRequest request);

    List<EmployeeLeaveResponse> createEmployeeLeaves(List<EmployeeLeaveRequest> requests);

    EmployeeLeaveUpdateResponse updateEmployeeLeave(Long id, EmployeeLeaveUpdateRequest request);

    EmployeeLeaveApprovalResponse updateLeaveStatus(Long id, EmployeeLeaveApprovalRequest request);

    void deleteEmployeeLeave(Long id);

}
