package org.example.springhospital.repositories;

import org.example.springhospital.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient,Long> {
    Patient findPatientByNom(String name);
}
