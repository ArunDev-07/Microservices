package com.arun.department_service.Repository;



import com.arun.department_service.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepo
        extends JpaRepository<Department, Long> {
}