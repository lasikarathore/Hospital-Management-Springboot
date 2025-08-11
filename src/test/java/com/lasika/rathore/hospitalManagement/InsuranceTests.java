package com.lasika.rathore.hospitalManagement;

import com.lasika.rathore.hospitalManagement.entity.Appointment;
import com.lasika.rathore.hospitalManagement.entity.Insurance;
import com.lasika.rathore.hospitalManagement.entity.Patient;
import com.lasika.rathore.hospitalManagement.repository.PatientRepository;
import com.lasika.rathore.hospitalManagement.service.AppointmentService;
import com.lasika.rathore.hospitalManagement.service.InsuranceService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;


@SpringBootTest
    public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 12, 12))
                .build();

        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);

        System.out.println(patient);

       var newPatient = insuranceService.disaccociateInsuranceFromPatient(patient.getId());

           System.out.println(newPatient);
    }

    @Test
    public void testCreateAppointment() {
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Cancer")
                .build();


        // var newAppointment = appointmentService.createNewAppointment(appointment, 1L, 2L);

        // System.out.println(newAppointment);

       // var updatedAppointment = appointmentService.reAssignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);

      //  System.out.println(updatedAppointment);

    }











}
