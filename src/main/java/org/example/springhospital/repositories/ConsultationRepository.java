package org.example.springhospital.repositories;

import org.example.springhospital.entities.Consultation;
import org.example.springhospital.entities.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultationRepository extends JpaRepository<Consultation,Long> {
}
