package com.arun.employee_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDTO {

    private Long id;
    private String departmentName;
    private String departmentCode;
    private String departmentDescription;
}