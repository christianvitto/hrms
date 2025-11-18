package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.attendance.request.AttendanceUpdateRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeInRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeOutRequest;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceResponse;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceUpdateResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeInResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeOutResponse;
import com.chanongakyat.hrms.entity.Attendance;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.exception.custom.attendance.AttendanceAlreadyOpenException;
import com.chanongakyat.hrms.mapper.AttendanceMapper;
import com.chanongakyat.hrms.repository.AttendanceRepository;
import com.chanongakyat.hrms.services.AttendanceService;
import com.chanongakyat.hrms.services.EmployeeService;
import com.chanongakyat.hrms.utils.DateUtils;
import com.chanongakyat.hrms.utils.TimeUtils;
import com.chanongakyat.hrms.validator.attendance.AttendanceValidator;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;
    private final AttendanceValidator attendanceValidator;
    private final EmployeeService employeeService;

    @Override
    public Attendance getAttendanceByIdAndEmployee(Long id, Long employeeId) {
        return attendanceRepository.findByIdAndEmployeeId(id, employeeId)
                .orElseThrow(() -> new EntityNotFoundException("Attendance not found for employee id " + employeeId));
    }

    @Override
    public Attendance getAttendanceEntityById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Attendance with id " + id + " not found"));
    }

    @Override
    public List<AttendanceResponse> getAllAttendance() {
        return attendanceMapper.toAttendanceResponseList(attendanceRepository.findAll());
    }

    @Override
    public AttendanceResponse getAttendance(Long id) {
        return attendanceMapper.toAttendanceResponse(getAttendanceEntityById(id));
    }

    @Override
    @Transactional
    public TimeInResponse timeIn(TimeInRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());

        Optional<Attendance> openAttendance = attendanceRepository
                .findTopByEmployeeIdAndTimeOutIsNullOrderByTimeInDesc(employee.getId());

        if (openAttendance.isPresent()) {
            throw new AttendanceAlreadyOpenException("Previous attendance is still open. Please time out before clocking in again.");
        }

        Attendance attendance = new Attendance(employee, DateUtils.todayInManila(), ZonedDateTime.now());
        Attendance savedTimeIn = attendanceRepository.save(attendance);

        return attendanceMapper.toTimeInResponse(savedTimeIn);
    }

    @Override
    @Transactional
    public TimeOutResponse timeOut(TimeOutRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());

        Attendance attendance = attendanceRepository
                .findTopByEmployeeIdAndTimeOutIsNullOrderByTimeInDesc(employee.getId())
                .orElseThrow(() -> new EntityNotFoundException("No open attendance record found for employee."));

        attendanceValidator.validateTimeOut(attendance);

        attendance.setTimeOut(ZonedDateTime.now());

        setWorkDuration(attendance);

        return attendanceMapper.toTimeOutResponse(attendance);
    }

    @Override
    @Transactional
    public AttendanceUpdateResponse updateAttendance(Long id, AttendanceUpdateRequest request) {
        Attendance attendance = getAttendanceByIdAndEmployee(id, request.getEmployeeId());

        if (request.getTimeIn() != null) {
            attendance.setTimeIn(request.getTimeIn());
        }
        if (request.getTimeOut() != null) {
            attendance.setTimeOut(request.getTimeOut());
        }

        attendanceValidator.validateAttendanceUpdate(attendance.getTimeIn(), attendance.getTimeOut());

        if (attendance.getTimeIn() != null && attendance.getTimeOut() != null) {
            setWorkDuration(attendance);
        }

        return attendanceMapper.toAttendanceUpdateResponse(attendance);
    }

    private void setWorkDuration (Attendance attendance) {
        Duration workDuration = Duration.between(attendance.getTimeIn(), attendance.getTimeOut());
        attendance.setDuration(TimeUtils.formatDuration(workDuration));
    }

    @Override
    @Transactional
    public void deleteAttendance(Long id) {
        Attendance attendance = getAttendanceEntityById(id);

        attendanceRepository.delete(attendance);
    }

    @Override
    @Transactional
    public void deleteAttendance(Long id,  Long employeeId){
        Attendance attendance = getAttendanceByIdAndEmployee(id, employeeId);

        attendanceRepository.delete(attendance);
    }

    @Override
    public byte[] generateQrCode() throws WriterException, IOException {
        String baseUrl = "http://localhost:8080/api/v1/attendances/time-in";

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(baseUrl, BarcodeFormat.QR_CODE, 250, 250);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

        return outputStream.toByteArray();
    }
}
