package com.lasika.rathore.hospitalManagement;


import com.lasika.rathore.hospitalManagement.dto.BloodGroupCountReponseEntity;
import com.lasika.rathore.hospitalManagement.entity.Patient;
import com.lasika.rathore.hospitalManagement.entity.type.BloodGroupType;
import com.lasika.rathore.hospitalManagement.repository.PatientRepository;
import com.lasika.rathore.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {


  @Autowired
  private PatientRepository patientRepository;

  @Autowired
  private PatientService patientService;

@Test
    public void testPatientRepository() {


   List<Patient> patientList = patientRepository.findAllPatientWithAppointment ();
    System.out.println(patientList);



}

@Test
    public void testTransactionMethods(){

    // Patient patient = patientService.getPatientById(1L);



    // Patient patient = patientRepository.findByName("Diya Patel");

    //List<Patient> patientList= patientRepository.findByBirthDateOrEmail(LocalDate.of(1988,3,15), "diya.patel@example.com");

   // List<Patient> patientList= patientRepository.findByNameContaining("Di");

   //  List<Patient> patientList= patientRepository.findByNameContainingOrderByIdDesc("Di");


   // List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1993, 3, 14));



  Page<Patient> patientList = patientRepository.findAllPatient(PageRequest.of(0,2, Sort.by("name")));

    for(Patient patient: patientList) {
     System.out.println(patient);
    }


//    List<BloodGroupCountReponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
//    for(BloodGroupCountReponseEntity bloodGroupCountResponse: bloodGroupList) {
//        System.out.println(bloodGroupCountResponse);
//    }







}

}


