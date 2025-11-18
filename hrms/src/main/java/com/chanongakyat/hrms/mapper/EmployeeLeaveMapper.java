package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveApprovalResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveUpdateResponse;
import com.chanongakyat.hrms.entity.EmployeeLeave;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EmployeeMapper.class, LeaveTypeMapper.class})
public interface EmployeeLeaveMapper {

    EmployeeLeaveMapper INSTANCE = Mappers.getMapper(EmployeeLeaveMapper.class);

    List<EmployeeLeaveResponse> toEmployeeLeaveResponseList(List<EmployeeLeave> employeeLeaves);

    EmployeeLeaveResponse toEmployeeLeaveResponse(EmployeeLeave employeeLeave);

    EmployeeLeaveUpdateResponse toEmployeeLeaveUpdateResponse(EmployeeLeave employeeLeave);

    EmployeeLeaveApprovalResponse toEmployeeLeaveApprovalResponse(EmployeeLeave employeeLeave);

    @Mapping(target = "employee", source = "employeeId")
    @Mapping(target = "leaveType", source = "leaveTypeId")
    @Mapping(target = "status", defaultExpression = "java(com.chanongakyat.hrms.enums.LeaveStatus.PENDING)")
    EmployeeLeave toEmployeeLeave(EmployeeLeaveRequest employeeLeaveRequest);

    default EmployeeLeave toEmployeeLeave(Long id) {
        if (id == null) return null;
        EmployeeLeave employeeLeave = new EmployeeLeave();
        employeeLeave.setId(id);
        return employeeLeave;
    }

}
