package com.codewithkansal.employeeservice.service;

import com.codewithkansal.employeeservice.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name= "DEPARTMENT-SERVICE" ,url = "http://localhost:8080")
public interface APIClient {

    // Build get department rest api
    @GetMapping("/api/departments/{department-code}")
    DepartmentDto getDepartment(@PathVariable("department-code") String departmentCode);
}
