package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.attendance.request.AttendanceRequest;
import com.chanongakyat.hrms.dto.attendance.request.AttendanceUpdateRequest;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceResponse;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceUpdateResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeInResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeOutResponse;
import com.chanongakyat.hrms.entity.Attendance;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EmployeeMapper.class})
public interface AttendanceMapper {

    AttendanceMapper INSTANCE = Mappers.getMapper(AttendanceMapper.class);

    List<AttendanceResponse> toAttendanceResponseList(List<Attendance> attendanceList);

    AttendanceResponse toAttendanceResponse(Attendance attendance);

    AttendanceUpdateResponse toAttendanceUpdateResponse(Attendance attendance);

    TimeInResponse toTimeInResponse(Attendance attendance);

    TimeOutResponse toTimeOutResponse(Attendance attendance);

    @Mapping(target = "employee", source = "employeeId")
    Attendance toAttendance(AttendanceRequest attendanceRequest);

    @Mapping(target = "employee", source = "employeeId")
    Attendance toAttendance(AttendanceUpdateRequest  attendanceUpdateRequest);

    default Attendance toAttendance(Long id) {
        if (id == null) return null;
        Attendance attendance = new Attendance();
        attendance.setId(id);
        return attendance;
    }

}
