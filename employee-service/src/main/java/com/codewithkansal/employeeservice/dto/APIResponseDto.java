package com.codewithkansal.employeeservice.dto;

public class APIResponseDto {

    public APIResponseDto(){}
    public APIResponseDto(EmployeeDto employee, DepartmentDto department) {
        this.employee = employee;
        this.department = department;
    }

    private EmployeeDto employee;
    private DepartmentDto department;


    public EmployeeDto getEmployee() {
        return employee;
    }

    public void setEmployee(EmployeeDto employee) {
        this.employee = employee;
    }

    public DepartmentDto getDepartment() {
        return department;
    }

    public void setDepartment(DepartmentDto department) {
        this.department = department;
    }
}
