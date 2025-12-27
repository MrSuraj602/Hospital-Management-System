package com.suraj.HospitalMangementSystem.controller;

import com.suraj.HospitalMangementSystem.entity.Doctor;
import com.suraj.HospitalMangementSystem.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping("/doctors")
    public List<Doctor> getAllDoctors(){

        return doctorService.getAllDoctors();
    }
    @GetMapping("/doctor/{id}")
    public Doctor getDoctorById(@PathVariable int id){
        Doctor doctor = doctorService.getDoctorById(id);

        if(doctor == null) throw new RuntimeException("Doctor NOT Found With ID"+id);

        return doctor;
    }

    @PostMapping("/doctor")
    public void createDoctor(@RequestBody Doctor doctor){
        doctorService.createDoctor(doctor);
    }
    @DeleteMapping("/doctor/{id}")
    public void deleteDoctorById(@PathVariable int id){
        doctorService.deleteDoctorById(id);
    }


}
