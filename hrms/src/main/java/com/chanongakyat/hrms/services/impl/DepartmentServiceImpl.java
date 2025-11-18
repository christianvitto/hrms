package com.chanongakyat.hrms.services.impl;

import com.chanongakyat.hrms.dto.department.request.DepartmentRequest;
import com.chanongakyat.hrms.dto.department.response.DepartmentResponse;
import com.chanongakyat.hrms.entity.Department;
import com.chanongakyat.hrms.mapper.DepartmentMapper;
import com.chanongakyat.hrms.repository.DepartmentRepository;
import com.chanongakyat.hrms.services.DepartmentService;
import com.chanongakyat.hrms.validator.department.DepartmentValidator;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;
    private final DepartmentValidator departmentValidator;

    @Override
    public Department getDepartmentEntityById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department with id " + id + " not found!"));
    }

    @Override
    public List<DepartmentResponse> getAllDepartments() {
        return departmentMapper.toDepartmentResponseList(departmentRepository.findAll());
    }

    @Override
    public DepartmentResponse getDepartmentById(Long id) {
        return departmentMapper.toDepartmentResponse(getDepartmentEntityById(id));
    }

    @Override
    @Transactional
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        departmentValidator.validateRequest(request.getName());

        Department department = departmentMapper.toDepartment(request);
        Department savedDepartment = departmentRepository.save(department);
        return departmentMapper.toDepartmentResponse(savedDepartment);
    }

    @Override
    public List<DepartmentResponse> createDepartments(List<DepartmentRequest> requests) {
        List<Department> departments = requests.stream()
                .map(departmentMapper::toDepartment)
                .toList();

        List<Department> savedDepartments = departmentRepository.saveAll(departments);
        return departmentMapper.toDepartmentResponseList(savedDepartments);
    }

    @Override
    @Transactional
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request) {
        departmentValidator.validateRequest(request.getName());

        Department department = getDepartmentEntityById(id);
        department.setName(request.getName());

        return departmentMapper.toDepartmentResponse(department);
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        Department department = getDepartmentEntityById(id);

        departmentRepository.delete(department);
    }
}
