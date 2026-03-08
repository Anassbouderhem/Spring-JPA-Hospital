package org.example.springhospital;

import org.example.springhospital.entities.*;
import org.example.springhospital.repositories.ConsultationRepository;
import org.example.springhospital.repositories.MedecinRepository;
import org.example.springhospital.repositories.PatientRepository;
import org.example.springhospital.repositories.RendezVousRepository;
import org.example.springhospital.service.IHospitalService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import javax.xml.crypto.Data;
import java.time.LocalDate;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringHospitalApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringHospitalApplication.class, args);
    }


    @Bean
    CommandLineRunner start(IHospitalService  hospitalService, PatientRepository patientRepository, RendezVousRepository rendezVousRepository,MedecinRepository medecinRepository){
        return args -> {
            Stream.of("Ali","Said","Fatima")
                    .forEach(name->{
                        Patient patient = new Patient();
                        patient.setNom(name);
                        patient.setEmail("patient@hospital.com");
                        patient.setDateNaissance(LocalDate.of(2000,1,1));
                        patient.setMalade(false);
                        hospitalService.savePatient(patient);
                    });
            Stream.of("anass","yahya","meryam")
                    .forEach(name->{
                        Medecin medecin = new Medecin();
                        medecin.setNom(name);
                        medecin.setEmail(name+"-med@hospital.com");
                        medecin.setSpecialite("Cardiologie");
                        hospitalService.saveMedecin(medecin);
                    });
            Patient patient=patientRepository.findPatientByNom("Said");
            Medecin medecin = medecinRepository.findMedecinByNom("yahya");
            RendezVous rendezVous = new RendezVous();
            rendezVous.setDate(LocalDate.of(2026,3,7));
            rendezVous.setStatus(StatusRDV.DONE);
            rendezVous.setMedecin(medecin);
            rendezVous.setPatient(patient);
            hospitalService.saveRDV(rendezVous);

            RendezVous rdv=rendezVousRepository.findAll().get(0);
            Consultation consultation=new Consultation();
            consultation.setDateConsultation(rdv.getDate());
            consultation.setRendezVous(rdv);
            consultation.setRapport("Rapport de la consultation .....");
            hospitalService.saveConsultation(consultation);
        };
    }
    }
