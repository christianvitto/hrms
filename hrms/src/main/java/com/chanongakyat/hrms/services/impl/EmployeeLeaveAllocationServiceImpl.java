package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationDeleteRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.request.EmployeeLeaveAllocationUpdateRequest;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationResponse;
import com.chanongakyat.hrms.dto.employeeLeaveAllocation.response.EmployeeLeaveAllocationUpdateResponse;
import com.chanongakyat.hrms.entity.Employee;
import com.chanongakyat.hrms.entity.EmployeeLeaveAllocation;
import com.chanongakyat.hrms.entity.LeaveType;
import com.chanongakyat.hrms.mapper.EmployeeLeaveAllocationMapper;
import com.chanongakyat.hrms.repository.EmployeeLeaveAllocationRepository;
import com.chanongakyat.hrms.services.EmployeeLeaveAllocationService;
import com.chanongakyat.hrms.services.EmployeeService;
import com.chanongakyat.hrms.services.LeaveTypeService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeLeaveAllocationServiceImpl implements EmployeeLeaveAllocationService {

    private final EmployeeLeaveAllocationRepository employeeLeaveAllocationRepository;
    private final EmployeeLeaveAllocationMapper employeeLeaveAllocationMapper;
    private final LeaveTypeService leaveTypeService;
    private final EmployeeService employeeService;

    @Override
    public EmployeeLeaveAllocation getEmployeeLeaveAllocationEntityById(Long id) {
        return employeeLeaveAllocationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee leave allocation with id " + id + " not found!"));
    }

    @Override
    public EmployeeLeaveAllocation updateEntity(EmployeeLeaveAllocation leaveAllocation) {
        return employeeLeaveAllocationRepository.save(leaveAllocation);
    }

    @Override
    public EmployeeLeaveAllocation getEntityByEmployeeAndLeaveType(Employee employee, LeaveType leaveType) {
        return employeeLeaveAllocationRepository.findByEmployeeAndLeaveType(employee, leaveType)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Employee leave allocation not found for employee: " + employee.getFirstName()
                                + " " + employee.getLastName() + " with leave type: " + leaveType.getName()
                ));
    }

    @Override
    public List<EmployeeLeaveAllocationResponse> getAllEmployeeLeaveAllocation() {
        return employeeLeaveAllocationMapper.toEmployeeLeaveAllocationResponseList(employeeLeaveAllocationRepository.findAll());
    }

    @Override
    public EmployeeLeaveAllocationResponse getEmployeeLeaveAllocation(Long id) {
        return employeeLeaveAllocationMapper.toEmployeeLeaveAllocationResponse(getEmployeeLeaveAllocationEntityById(id));
    }

    @Override
    @Transactional
    public EmployeeLeaveAllocationResponse createEmployeeLeaveAllocation(EmployeeLeaveAllocationRequest request) {
        EmployeeLeaveAllocation employeeLeaveAllocation = employeeLeaveAllocationMapper.toEmployeeLeaveAllocation(request);
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());
        LeaveType leaveType = leaveTypeService.getLeaveTypeEntityById(request.getLeaveTypeId());
        employeeLeaveAllocation.setEmployee(employee);
        employeeLeaveAllocation.setLeaveType(leaveType);

        EmployeeLeaveAllocation savedEmployeeLeaveAllocation = employeeLeaveAllocationRepository.save(employeeLeaveAllocation);
        return employeeLeaveAllocationMapper.toEmployeeLeaveAllocationResponse(savedEmployeeLeaveAllocation);
    }

    @Override
    @Transactional
    public List<EmployeeLeaveAllocationResponse> createEmployeeLeaveAllocations(List<EmployeeLeaveAllocationRequest> requests) {
        List<EmployeeLeaveAllocation> employeeLeaveAllocationList = requests.stream()
                .map(employeeLeaveAllocationMapper::toEmployeeLeaveAllocation)
                .toList();
        List<EmployeeLeaveAllocation> savedEmployeeLeaveAllocationList = employeeLeaveAllocationRepository.saveAll(employeeLeaveAllocationList);
        return employeeLeaveAllocationMapper.toEmployeeLeaveAllocationResponseList(savedEmployeeLeaveAllocationList);
    }

    @Override
    @Transactional
    public EmployeeLeaveAllocationUpdateResponse updateEmployeeLeaveAllocation(EmployeeLeaveAllocationUpdateRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());
        LeaveType leaveType = leaveTypeService.getLeaveTypeEntityById(request.getLeaveTypeId());

        EmployeeLeaveAllocation employeeLeaveAllocation = getEntityByEmployeeAndLeaveType(employee, leaveType);
        employeeLeaveAllocation.setLeaveCredits(request.getLeaveCredits());

        return employeeLeaveAllocationMapper.toEmployeeLeaveAllocationUpdateResponse(employeeLeaveAllocation);
    }

    @Override
    @Transactional
    public void deleteEmployeeLeaveAllocation(EmployeeLeaveAllocationDeleteRequest request) {
        Employee employee = employeeService.getEmployeeEntityById(request.getEmployeeId());
        LeaveType leaveType = leaveTypeService.getLeaveTypeEntityById(request.getLeaveTypeId());
        EmployeeLeaveAllocation employeeLeaveAllocation = getEntityByEmployeeAndLeaveType(employee, leaveType);

        employeeLeaveAllocationRepository.delete(employeeLeaveAllocation);
    }
}
