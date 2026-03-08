package org.example.springhospital.web;

import org.example.springhospital.entities.Patient;
import org.example.springhospital.repositories.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PatientRestController {
    @Autowired
    private PatientRepository patientRepository;

    @GetMapping("/patients")
    List<Patient> patientsList(){
        return patientRepository.findAll();
    }
}
