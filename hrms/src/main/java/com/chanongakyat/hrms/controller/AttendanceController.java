package com.chanongakyat.hrms.controller;

import com.chanongakyat.hrms.dto.attendance.request.AttendanceUpdateRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeInRequest;
import com.chanongakyat.hrms.dto.attendance.request.TimeOutRequest;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceResponse;
import com.chanongakyat.hrms.dto.attendance.response.AttendanceUpdateResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeInResponse;
import com.chanongakyat.hrms.dto.attendance.response.TimeOutResponse;
import com.chanongakyat.hrms.services.AttendanceService;
import com.google.zxing.WriterException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/attendances")
public class AttendanceController {

    private  final AttendanceService attendanceService;

    @GetMapping
    public List<AttendanceResponse> getAllAttendance() {
        return attendanceService.getAllAttendance();
    }

    @GetMapping("/{id}")
    public AttendanceResponse getAttendance(@PathVariable Long id) {
        return attendanceService.getAttendance(id);
    }

    @PostMapping("/time-in")
    public ResponseEntity<TimeInResponse> timeIn(@Valid @RequestBody TimeInRequest request) {
        return new ResponseEntity<>(attendanceService.timeIn(request), HttpStatus.CREATED);
    }

    @PostMapping("/time-out")
    public ResponseEntity<TimeOutResponse> timeOut(@Valid @RequestBody TimeOutRequest request) {
        return new ResponseEntity<>(attendanceService.timeOut(request), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AttendanceUpdateResponse> updateAttendance(@PathVariable Long id, @Valid @RequestBody AttendanceUpdateRequest request) {
        return new ResponseEntity<>(attendanceService.updateAttendance(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(@PathVariable Long id) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping(value = "/generate-qr", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generateTimeInQr() throws WriterException, IOException {
        return new ResponseEntity<>(attendanceService.generateQrCode(), HttpStatus.OK);
    }

}
