package com.lasika.rathore.hospitalManagement.repository;

import com.lasika.rathore.hospitalManagement.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}