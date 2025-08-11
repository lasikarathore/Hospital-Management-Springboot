package com.lasika.rathore.hospitalManagement.repository;

import com.lasika.rathore.hospitalManagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}