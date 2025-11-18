package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.attendance.request.AttendanceUpdateRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeInRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeOutRequest;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceResponse;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceUpdateResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeInResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeOutResponse;
import com.chanongakyat.hrms.entity.Attendance;
import com.google.zxing.WriterException;

import java.io.IOException;
import java.util.List;

public interface AttendanceService {

    Attendance getAttendanceByIdAndEmployee(Long id, Long employeeId);

    Attendance getAttendanceEntityById(Long id);

    List<AttendanceResponse> getAllAttendance();

    AttendanceResponse getAttendance(Long id);

    TimeInResponse timeIn(TimeInRequest request);

    TimeOutResponse timeOut(TimeOutRequest request);

    AttendanceUpdateResponse updateAttendance(Long id, AttendanceUpdateRequest request);

    void deleteAttendance(Long id);

    void deleteAttendance(Long id,  Long employeeId);

    byte[] generateQrCode() throws WriterException, IOException;
}
