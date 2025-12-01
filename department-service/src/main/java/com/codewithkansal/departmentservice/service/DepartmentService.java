package com.codewithkansal.departmentservice.service;


import com.codewithkansal.departmentservice.dto.DepartmentDto;

import java.util.List;

public interface DepartmentService {
    DepartmentDto saveDepartment(DepartmentDto departmentDto);

    DepartmentDto getDepartmentByCode(String code);

    List<DepartmentDto> getAllDepartments();
}
