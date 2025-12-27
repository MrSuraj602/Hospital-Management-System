package com.suraj.HospitalMangementSystem.service;

import com.suraj.HospitalMangementSystem.entity.Patient;
import com.suraj.HospitalMangementSystem.repo.PatientRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatitentService {

    private final PatientRepo patientRepo;
   public PatitentService (PatientRepo patientRepo){
       this.patientRepo = patientRepo;
   }

    public List<Patient> getAllPatient() {
        return patientRepo.findAll();
    }

    public Patient getPatientById(int id) {
        return patientRepo.findById(id).orElse(null);
    }

    public void createPatient(Patient patient) {
       patientRepo.save(patient);
    }

    public void deletePatientById(int id) {
       patientRepo.deleteById(id);
    }
}
