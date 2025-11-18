package com.chanongakyat.hrms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDate;
import java.time.ZonedDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Attendance {

    public Attendance(Employee employee, LocalDate date, ZonedDateTime timeIn) {
        this.employee = employee;
        this.date = date;
        this.timeIn = timeIn;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate date;
    private ZonedDateTime timeIn;
    private ZonedDateTime timeOut;

    private String duration;

}
