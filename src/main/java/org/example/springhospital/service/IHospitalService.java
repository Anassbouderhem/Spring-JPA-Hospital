package org.example.springhospital.service;

import org.example.springhospital.entities.Consultation;
import org.example.springhospital.entities.Medecin;
import org.example.springhospital.entities.Patient;
import org.example.springhospital.entities.RendezVous;

public interface IHospitalService {
    Patient savePatient(Patient patient);
    Medecin saveMedecin(Medecin medecin);
    RendezVous saveRDV(RendezVous rendezVous);
    Consultation saveConsultation(Consultation consultation);
}
