package com.lasika.rathore.hospitalManagement.repository;

import com.lasika.rathore.hospitalManagement.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}