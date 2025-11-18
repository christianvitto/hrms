package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.leaveType.request.LeaveTypeRequest;
import com.chanongakyat.hrms.dto.leaveType.response.LeaveTypeResponse;
import com.chanongakyat.hrms.entity.LeaveType;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LeaveTypeMapper {

    LeaveTypeMapper INSTANCE = Mappers.getMapper(LeaveTypeMapper.class);

    List<LeaveTypeResponse> toLeaveTypeResponseList(List<LeaveType> leaveTypes);

    LeaveTypeResponse toLeaveTypeResponse(LeaveType leaveType);

    LeaveType toLeaveTypeEntity(LeaveTypeRequest leaveTypeRequest);

    default LeaveType toLeaveType(Long id) {
        if (id == null) return null;
        LeaveType leaveType = new LeaveType();
        leaveType.setId(id);
        return leaveType;
    }

}
