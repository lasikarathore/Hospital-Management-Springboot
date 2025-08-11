package com.lasika.rathore.hospitalManagement.repository;

import com.lasika.rathore.hospitalManagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}