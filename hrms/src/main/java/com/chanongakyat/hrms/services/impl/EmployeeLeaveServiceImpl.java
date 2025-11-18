package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveApprovalRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveRequest;
import com.chanongakyat.hrms.dto.employeeLeave.request.EmployeeLeaveUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveApprovalResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveResponse;
import com.chanongakyat.hrms.dto.employeeLeave.response.EmployeeLeaveUpdateResponse;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeave;
import com.chanongakyat.hrms.entity.EmployeeLeaveAllocation;
import com.chanongakyat.hrms.entity.LeaveType;
import com.chanongakyat.hrms.enums.LeaveStatus;
import com.chanongakyat.hrms.mapper.EmployeeLeaveMapper;
import com.chanongakyat.hrms.repository.EmployeeLeaveRepository;
import com.chanongakyat.hrms.services.EmployeeLeaveAllocationService;
import com.chanongakyat.hrms.services.EmployeeLeaveService;
import com.chanongakyat.hrms.services.EmployeeService;
import com.chanongakyat.hrms.services.LeaveTypeService;
import com.chanongakyat.hrms.utils.DateUtils;
import com.chanongakyat.hrms.validator.employeeLeave.EmployeeLeaveValidator;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeLeaveServiceImpl implements EmployeeLeaveService {

    private final EmployeeLeaveRepository employeeLeaveRepository;
    private final EmployeeLeaveMapper employeeLeaveMapper;
    private final EmployeeLeaveValidator employeeLeaveValidator;
    private final EmployeeService employeeService;
    private final LeaveTypeService leaveTypeService;
    private final EmployeeLeaveAllocationService employeeLeaveAllocationService;

    @Override
    public EmployeeLeave getEmployeeLeaveEntityById(Long id) {
        return employeeLeaveRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee leave with id " + id + " not found!"));
    }

    @Override
    public List<EmployeeLeaveResponse> getEmployeeLeaves() {
        return employeeLeaveMapper.toEmployeeLeaveResponseList(employeeLeaveRepository.findAll());
    }

    @Override
    public EmployeeLeaveResponse getEmployeeLeave(Long id) {
        return employeeLeaveMapper.toEmployeeLeaveResponse(getEmployeeLeaveEntityById(id));
    }

    @Override
    @Transactional
    public EmployeeLeaveResponse createEmployeeLeave(EmployeeLeaveRequest request) {
        EmployeeLeave employeeLeave = getEmployeeLeave(request);
        EmployeeLeave savedEmployeeLeave = employeeLeaveRepository.save(employeeLeave);

        return employeeLeaveMapper.toEmployeeLeaveResponse(savedEmployeeLeave);
    }

    @Override
    @Transactional
    public List<EmployeeLeaveResponse> createEmployeeLeaves(List<EmployeeLeaveRequest> requests) {
        List<EmployeeLeave> employeeLeaves = requests.stream()
                .map(this::getEmployeeLeave)
                .toList();

        List<EmployeeLeave> savedEmployeeLeaves = employeeLeaveRepository.saveAll(employeeLeaves);
        return employeeLeaveMapper.toEmployeeLeaveResponseList(savedEmployeeLeaves);
    }

    private EmployeeLeave getEmployeeLeave(EmployeeLeaveRequest request) {
        Employee employee = validateAndBuildEmployee(request);
        LeaveType leaveType = getLeaveType(request);

        EmployeeLeave employeeLeave = employeeLeaveMapper.toEmployeeLeave(request);
        employeeLeave.setEmployee(employee);
        employeeLeave.setLeaveType(leaveType);
        return employeeLeave;
    }

    private LeaveType getLeaveType(EmployeeLeaveRequest request) {
        return leaveTypeService.getLeaveTypeEntityById(request.getLeaveTypeId());
    }

    private Employee validateAndBuildEmployee(EmployeeLeaveRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());
        employeeLeaveValidator.validateEmployeeStatus(employee);
        return employee;
    }

    @Override
    @Transactional
    public EmployeeLeaveUpdateResponse updateEmployeeLeave(Long id, EmployeeLeaveUpdateRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());
        LeaveType leaveType = leaveTypeService.getLeaveTypeEntityById(request.getLeaveTypeId());

        EmployeeLeave employeeLeave = getEmployeeLeaveEntityById(id);
        employeeLeave.setEmployee(employee);
        employeeLeave.setLeaveType(leaveType);
        employeeLeave.setStartDate(request.getStartDate());
        employeeLeave.setEndDate(request.getEndDate());
        employeeLeave.setStatus(request.getStatus());
        employeeLeave.setReason(request.getReason());

        return employeeLeaveMapper.toEmployeeLeaveUpdateResponse(employeeLeave);
    }

    @Override
    @Transactional
    public EmployeeLeaveApprovalResponse updateLeaveStatus(Long id, EmployeeLeaveApprovalRequest request) {
        EmployeeLeave employeeLeave = getEmployeeLeaveEntityById(id);

        employeeLeaveValidator.validateEmployeeStatus(employeeLeave.getEmployee());

        switch (request.getStatus()) {
            case APPROVED -> approveLeave(employeeLeave, request);
            case REJECTED -> rejectLeave(employeeLeave);
            case CANCELLED -> cancelLeave(employeeLeave, request);
            default -> throw new IllegalArgumentException(
                    "Invalid leave status: " + request.getStatus() + ". Allowed values are APPROVED, REJECTED, or CANCELLED."
            );
        }

        return employeeLeaveMapper.toEmployeeLeaveApprovalResponse(employeeLeave);
    }

    private void approveLeave(EmployeeLeave leave, EmployeeLeaveApprovalRequest request) {
        employeeLeaveValidator.validateApprovalRequest(leave, request);

        leave.setStatus(LeaveStatus.APPROVED);
        leave.setDecisionDate(DateUtils.todayInManila());

        long leaveDays = calculateLeaveDays(leave.getStartDate(), leave.getEndDate());
        deductLeave(leave.getEmployee(), leave.getLeaveType(), (int) leaveDays);
    }

    private void cancelLeave(EmployeeLeave leave, EmployeeLeaveApprovalRequest request) {
        employeeLeaveValidator.validateCancelRequest(leave, request);

        leave.setStatus(LeaveStatus.CANCELLED);
        leave.setCancelledDate(DateUtils.todayInManila());

        long leaveDays = calculateLeaveDays(leave.getStartDate(), leave.getEndDate());
        restoreLeave(leave.getEmployee(), leave.getLeaveType(), (int) leaveDays);
    }

    private void rejectLeave(EmployeeLeave leave) {
        leave.setStatus(LeaveStatus.REJECTED);
        leave.setDecisionDate(LocalDate.now());
    }

    private long calculateLeaveDays(LocalDate start, LocalDate end) {
        return ChronoUnit.DAYS.between(start, end) + 1;
    }

    private void restoreLeave(Employee employee, LeaveType leaveType, Integer leaveAmount) {
        EmployeeLeaveAllocation leaveAllocation = employeeLeaveAllocationService.getEntityByEmployeeAndLeaveType(employee, leaveType);
        leaveAllocation.setLeaveCredits(leaveAllocation.getLeaveCredits() + leaveAmount);
        employeeLeaveAllocationService.updateEntity(leaveAllocation);
    }

    private void deductLeave(Employee employee, LeaveType leaveType, Integer leaveDeduction) {
        EmployeeLeaveAllocation leaveAllocation = employeeLeaveAllocationService.getEntityByEmployeeAndLeaveType(employee, leaveType);
        employeeLeaveValidator.validateLeaveDeduction(leaveAllocation.getLeaveCredits(), leaveDeduction);
        leaveAllocation.setLeaveCredits(leaveAllocation.getLeaveCredits() - leaveDeduction);
        employeeLeaveAllocationService.updateEntity(leaveAllocation);
    }

    @Override
    public void deleteEmployeeLeave(Long id) {
        EmployeeLeave employeeLeave = getEmployeeLeaveEntityById(id);

        employeeLeaveRepository.delete(employeeLeave);
    }

}
