package com.arun.employee_service.client;

import com.arun.employee_service.dto.DepartmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "DEPARTMENT-SERVICE"
)
public interface DepartmentClient {

    @GetMapping("/api/departments/{id}")
    DepartmentDTO getDepartment(
            @PathVariable Long id);
}