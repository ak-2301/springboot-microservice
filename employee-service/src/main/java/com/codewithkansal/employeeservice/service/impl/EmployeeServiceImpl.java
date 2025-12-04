package com.codewithkansal.employeeservice.service.impl;

import com.codewithkansal.employeeservice.dto.APIResponseDto;
import com.codewithkansal.employeeservice.dto.DepartmentDto;
import com.codewithkansal.employeeservice.dto.EmployeeDto;
import com.codewithkansal.employeeservice.entity.Employee;
import com.codewithkansal.employeeservice.mapper.EmployeeMapper;
import com.codewithkansal.employeeservice.repository.EmployeeRepository;
import com.codewithkansal.employeeservice.service.APIClient;
import com.codewithkansal.employeeservice.service.EmployeeService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    //private RestTemplate restTemplate;
    private WebClient webClient;
    private APIClient apiClient;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, APIClient apiClient,WebClient webClient) {
        this.employeeRepository = employeeRepository;
        this.apiClient=apiClient;
        this.webClient=webClient;
    }

    @Override
    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        Employee employee= EmployeeMapper.mapToEmployee(employeeDto);
        Employee savedEmp=employeeRepository.save(employee);

        EmployeeDto savedEmployeeDto=EmployeeMapper.mapToEmployeeDto(savedEmp);
        return  savedEmployeeDto;
    }

    @CircuitBreaker(name = "${spring.application.name}", fallbackMethod = "getDefaultDepartment")
   // @Retry(name = "${spring.application.name}", fallbackMethod = "getDefaultDepartment")
    @Override
    public APIResponseDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).get();

        //Using RestTemplate
//        ResponseEntity<DepartmentDto> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/departments/"+ employee.getDepartmentCode(),
//                DepartmentDto.class);
//        DepartmentDto departmentDto=responseEntity.getBody();

        //Using Web CLient

       DepartmentDto departmentDto= webClient.get().uri("http://localhost:8080/api/departments/"+ employee.getDepartmentCode())
                .retrieve()
                .bodyToMono(DepartmentDto.class)
                .block();


        //USing Feign
       //DepartmentDto departmentDto= apiClient.getDepartment(employee.getDepartmentCode());


        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);


        APIResponseDto apiResponseDto= new APIResponseDto();
        apiResponseDto.setEmployee(employeeDto);
        apiResponseDto.setDepartment(departmentDto);
        return apiResponseDto;
    }


    public APIResponseDto getDefaultDepartment(Long employeeId, Exception exception){
        Employee employee = employeeRepository.findById(employeeId).get();

        DepartmentDto departmentDto = new DepartmentDto();
        departmentDto.setDepartmentName("R&D Department");
        departmentDto.setDepartmentCode("RD001");
        departmentDto.setDepartmentDescription("Research and Development Department");

        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee);

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployee(employeeDto);
        apiResponseDto.setDepartment(departmentDto);
        return apiResponseDto;
    }
}
