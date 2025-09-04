package com.example.demoJPA1.controller;

import com.example.demoJPA1.repository.Patient;
import com.example.demoJPA1.service.PatientService;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.Random;

@RestController
@RequestMapping("/patients")
public class PatientController {

    Logger log = LoggerFactory.getLogger(PatientController.class);

    private final Faker faker = new Faker(new Locale("es"));
    private final Random random = new Random();

    @Autowired
    private PatientService patientService;


    @GetMapping
    public List<Patient> getAllPatients(){
        log.info("Aqui peticion");
        return patientService.getallPatients();
    }


    @PostMapping("/fake")
    public Patient creationFakePAtient(){

        Patient patient = new Patient();
        patient.setFullName(faker.name().fullName());
        patient.setDocument(faker.number().digits(8));
        patient.setAge(10 + random.nextInt(70) );
        patient.setGender(random.nextBoolean()?"M":"F");

        this.patientService.saveOnePatiend(patient);
        return patient;

    }





}
