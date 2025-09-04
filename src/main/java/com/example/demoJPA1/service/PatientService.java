package com.example.demoJPA1.service;

import com.example.demoJPA1.repository.PatienrRepository;
import com.example.demoJPA1.repository.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private static final Logger log = LoggerFactory.getLogger(PatientService.class);

    @Autowired
    private PatienrRepository patienrRepository;

    public List<Patient> getallPatients(){
        log.info("Aqui estamos en el service !!!");
        return patienrRepository.findAll();
    }

    public void saveOnePatiend(Patient p){
        this.patienrRepository.save(p);
        log.info("Aqui se guarda un paciente!!!");
    }




}