package com.arun.department_service.controller;

import com.arun.department_service.Entity.Department;
import com.arun.department_service.Service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService service;

    @PostMapping
    public Department createDepartment(
            @RequestBody Department department) {

        return service.saveDepartment(department);
    }

    @GetMapping("/{id}")
    public Department getDepartment(
            @PathVariable Long id) {

        return service.getDepartment(id);
    }
}