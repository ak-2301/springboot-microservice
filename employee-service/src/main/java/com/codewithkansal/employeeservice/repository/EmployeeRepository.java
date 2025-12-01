package com.codewithkansal.employeeservice.repository;

import com.codewithkansal.employeeservice.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
