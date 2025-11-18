package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.department.request.DepartmentRequest;
import com.chanongakyat.hrms.dto.department.response.DepartmentResponse;
import com.chanongakyat.hrms.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentMapper INSTANCE = Mappers.getMapper(DepartmentMapper.class);

    List<DepartmentResponse> toDepartmentResponseList(List<Department> departments);

    DepartmentResponse toDepartmentResponse(Department department);

    Department toDepartment(DepartmentRequest departmentRequest);

    default Department toDepartment(Long id) {
        if (id == null) return null;
        Department department = new Department();
        department.setId(id);
        return department;
    }

}