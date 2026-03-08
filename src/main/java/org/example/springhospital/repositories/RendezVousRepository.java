package org.example.springhospital.repositories;

import org.example.springhospital.entities.Medecin;
import org.example.springhospital.entities.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RendezVousRepository extends JpaRepository<RendezVous,String> {
}
