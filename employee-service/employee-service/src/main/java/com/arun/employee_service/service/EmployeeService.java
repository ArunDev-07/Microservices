package com.arun.employee_service.service;

import com.arun.employee_service.client.DepartmentClient;
import com.arun.employee_service.dto.DepartmentDTO;
import com.arun.employee_service.dto.EmployeeResponse;
import com.arun.employee_service.entity.Employee;
import com.arun.employee_service.repository.EmployeeRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;
    private final RestTemplate restTemplate;
    private final DepartmentClient departmentClient;

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public Employee getEmployee(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee Not Found"));
    }

    @CircuitBreaker(  name = "departmentService",
            fallbackMethod = "departmentFallback")
    public EmployeeResponse getEmployeeWithDepartment(Long id) {

        Employee employee = repository.findById(id)
                .orElseThrow();

        DepartmentDTO department =
               departmentClient.getDepartment(employee.getDepartmentId()) ;

        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(department)
                .build();
    }
    public EmployeeResponse departmentFallback(
            Long id,
            Exception ex) {

        Employee employee = repository.findById(id)
                .orElseThrow();

        DepartmentDTO department =
                DepartmentDTO.builder()
                        .id(0L)
                        .departmentName(
                                "Department Service Unavailable")
                        .departmentCode("N/A")
                        .departmentDescription(
                                "Fallback Response")
                        .build();

        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .email(employee.getEmail())
                .department(department)
                .build();
    }
}