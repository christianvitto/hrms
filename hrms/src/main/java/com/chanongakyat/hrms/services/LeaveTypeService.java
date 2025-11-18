package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.leaveType.request.LeaveTypeRequest;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.entity.LeaveType;

import java.util.List;

public interface LeaveTypeService {

    LeaveType getLeaveTypeEntityById(Long id);

    List<LeaveTypeResponse> getLeaveTypes();

    LeaveTypeResponse getLeaveType(Long id);

    LeaveTypeResponse createLeaveType(LeaveTypeRequest request);

    List<LeaveTypeResponse> createLeaveTypes(List<LeaveTypeRequest> requests);

    LeaveTypeResponse updateLeaveType(Long id, LeaveTypeRequest request);

    void deleteLeaveType(Long id);
}