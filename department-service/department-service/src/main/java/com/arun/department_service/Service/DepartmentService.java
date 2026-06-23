package com.arun.department_service.Service;

import com.arun.department_service.Entity.Department;
import com.arun.department_service.Repository.DepartmentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepo repository;

    public Department saveDepartment(Department department) {
        return repository.save(department);
    }

    public Department getDepartment(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Department Not Found"));
    }
}