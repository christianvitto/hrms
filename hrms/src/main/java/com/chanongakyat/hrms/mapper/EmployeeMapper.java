package com.chanongakyat.hrms.mapper;

import com.chanongakyat.hrms.dto.employee.request.EmployeeRequest;
import com.chanongakyat.hrms.dto.employee.response.EmployeeResponse;
import com.chanongakyat.hrms.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {DepartmentMapper.class})
public interface EmployeeMapper {

    EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);

    List<EmployeeResponse> toEmployeeResponseList(List<Employee> employees);

    EmployeeResponse toEmployeeResponse(Employee employee);

    @Mapping(target = "department", source = "departmentId")
    Employee toEmployee(EmployeeRequest employeeRequest);

    default Employee toEmployee(Long id) {
        if (id == null) return null;
        Employee employee = new Employee();
        employee.setId(id);
        return employee;
    }

}
