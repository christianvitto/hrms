package com.chanongakyat.hrms.repository;

import com.chanongakyat.hrms.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByIdAndEmployeeId(Long id, Long employeeId);
    Optional<Attendance> findTopByEmployeeIdAndTimeOutIsNullOrderByTimeInDesc(Long id);
}
