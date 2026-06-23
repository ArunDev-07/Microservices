package com.arun.employee_service.controller;

import com.arun.employee_service.dto.EmployeeResponse;
import com.arun.employee_service.entity.Employee;
import com.arun.employee_service.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    @PostMapping
    public Employee createEmployee(
            @RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable Long id) {

        return service.getEmployee(id);
    }
    @GetMapping("/with-department/{id}")
    public EmployeeResponse getEmployeeWithDepartment(
            @PathVariable Long id) {

        return service.getEmployeeWithDepartment(id);
    }
}