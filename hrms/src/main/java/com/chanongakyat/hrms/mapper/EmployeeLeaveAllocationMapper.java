package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationDeleteRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationResponse;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationUpdateResponse;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeaveAllocation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EmployeeMapper.class, LeaveTypeMapper.class})
public interface EmployeeLeaveAllocationMapper {

    EmployeeLeaveAllocationMapper INSTANCE = Mappers.getMapper(EmployeeLeaveAllocationMapper.class);

    @Mapping(target = "employee", source = "employeeId")
    @Mapping(target = "leaveType", source = "leaveTypeId")
    EmployeeLeaveAllocation toEmployeeLeaveAllocation(EmployeeLeaveAllocationRequest employeeLeaveAllocationRequest);

    @Mapping(target = "employee", source = "employeeId")
    @Mapping(target = "leaveType", source = "leaveTypeId")
    EmployeeLeaveAllocation toEmployeeLeaveAllocation(EmployeeLeaveAllocationUpdateRequest employeeLeaveAllocationUpdateRequest);

    @Mapping(target = "employee", source = "employeeId")
    @Mapping(target = "leaveType", source = "leaveTypeId")
    EmployeeLeaveAllocation toEmployeeLeaveAllocation(EmployeeLeaveAllocationDeleteRequest employeeLeaveAllocationDeleteRequest);

    List<EmployeeLeaveAllocationResponse> toEmployeeLeaveAllocationResponseList(List<EmployeeLeaveAllocation> employeeLeaveAllocationList);

    EmployeeLeaveAllocationResponse toEmployeeLeaveAllocationResponse(EmployeeLeaveAllocation employeeLeaveAllocation);

    EmployeeLeaveAllocationUpdateResponse toEmployeeLeaveAllocationUpdateResponse(EmployeeLeaveAllocation employeeLeaveAllocation);

    default EmployeeLeaveAllocation toEmployeeLeaveAllocation(Long id) {
        EmployeeLeaveAllocation employeeLeaveAllocation = new EmployeeLeaveAllocation();
        employeeLeaveAllocation.setId(id);
        return employeeLeaveAllocation;
    }

}
