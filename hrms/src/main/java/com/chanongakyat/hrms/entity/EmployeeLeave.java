package com.chanongakyat.hrms.entity;

import com.chanongakyat.hrms.enums.LeaveStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employee_leave")
public class EmployeeLeave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "leave_type_id")
    private LeaveType leaveType;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private LocalDate filedDate;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;

    @Column(nullable = false)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "approver_id")
    private Employee approver;
    private LocalDate decisionDate;

    @ManyToOne
    @JoinColumn(name = "cancelled_by_id")
    private Employee cancelledBy;
    private LocalDate cancelledDate;
}
