package org.example.springhospital.repositories;

import org.example.springhospital.entities.Medecin;
import org.example.springhospital.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedecinRepository extends JpaRepository<Medecin,Long> {
    Medecin findMedecinByNom(String name);
}
