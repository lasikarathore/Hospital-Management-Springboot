package com.lasika.rathore.hospitalManagement.repository;

import com.lasika.rathore.hospitalManagement.dto.BloodGroupCountReponseEntity;
import com.lasika.rathore.hospitalManagement.entity.Patient;
import com.lasika.rathore.hospitalManagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient,Long> {


    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email);


    List<Patient> findByBirthDateBetween(LocalDate startDate,LocalDate endDate);


    List<Patient> findByNameContaining(String query);

    List<Patient> findByNameContainingOrderByIdDesc(String query);


    @Query("SELECT p FROM Patient p where p.bloodGroupType = ?1")
    List<Patient> findByBloodGroup(@Param("bloodGroupType") BloodGroupType bloodGroupType);


   // @Query("SELECT p FROM Patient p where p.birthDate > :birthDate")
   // List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);


    @Query( "select new com.lasika.rathore.hospitalManagement.dto.BloodGroupCountReponseEntity(p.bloodGroupType," +
            " Count(p)) from Patient p group by p.bloodGroupType")

    List<BloodGroupCountReponseEntity> countEachBloodGroupType();

@Query(value = "select * from patient", nativeQuery = true)
Page<Patient> findAllPatient(Pageable pageable);

//@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
@Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments")

    List<Patient> findAllPatientWithAppointment();

}
