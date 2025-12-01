package com.codewithkansal.departmentservice.service.impl;

import com.codewithkansal.departmentservice.dto.DepartmentDto;
import com.codewithkansal.departmentservice.entity.Department;
import com.codewithkansal.departmentservice.mapper.DepartmentMapper;
import com.codewithkansal.departmentservice.repository.DepartmentRepository;
import com.codewithkansal.departmentservice.service.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
        //convert department dto into department
        Department department= DepartmentMapper.mapToDepartment(departmentDto);

        Department savedDepartment=departmentRepository.save(department);

        DepartmentDto savedDepartmentDto = DepartmentMapper.mapToDepartmentDto(savedDepartment);

        return savedDepartmentDto;
    }

    @Override
    public DepartmentDto getDepartmentByCode(String code) {
        Department department=departmentRepository.findByDepartmentCode(code);
        DepartmentDto departmentDto=DepartmentMapper.mapToDepartmentDto(department);
        return  departmentDto;
    }

    @Override
    public List<DepartmentDto> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream()
                .map(DepartmentMapper::mapToDepartmentDto)
                .collect(Collectors.toList());
    }

}
