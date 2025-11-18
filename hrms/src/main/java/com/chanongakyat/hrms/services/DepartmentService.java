package com.chanongakyat.hrms.services;

import com.chanongakyat.hrms.dto.department.request.DepartmentRequest;
import com.chanongakyat.hrms.dto.department.response.DepartmentResponse;
import com.chanongakyat.hrms.entity.Department;

import java.util.List;

public interface DepartmentService {

    Department getDepartmentEntityById(Long id);

    List<DepartmentResponse> getAllDepartments();

    DepartmentResponse getDepartmentById(Long id);

    DepartmentResponse createDepartment(DepartmentRequest request);

    List<DepartmentResponse> createDepartments(List<DepartmentRequest> requests);

    DepartmentResponse updateDepartment(Long id, DepartmentRequest request);

    void deleteDepartment(Long id);

}
