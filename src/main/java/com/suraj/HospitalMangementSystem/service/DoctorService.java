package com.suraj.HospitalMangementSystem.service;

import com.suraj.HospitalMangementSystem.entity.Doctor;
import com.suraj.HospitalMangementSystem.repo.DoctorRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepo doctorRepo;
    DoctorService(DoctorRepo doctorRepo){
        this.doctorRepo = doctorRepo;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepo.findAll();
    }

    public Doctor getDoctorById(int id) {
        return doctorRepo.findById(id).orElse(null);
    }

    public void createDoctor(Doctor doctor) {
        doctorRepo.save(doctor);
    }

    public void deleteDoctorById(int id) {
        doctorRepo.deleteById(id);
    }
}
