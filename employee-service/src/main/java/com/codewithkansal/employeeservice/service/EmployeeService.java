package com.codewithkansal.employeeservice.service;

import com.codewithkansal.employeeservice.dto.APIResponseDto;
import com.codewithkansal.employeeservice.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    APIResponseDto getEmployeeById(Long employeeId);
}
