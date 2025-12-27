package com.suraj.HospitalMangementSystem.controller;

import com.suraj.HospitalMangementSystem.entity.Patient;
import com.suraj.HospitalMangementSystem.service.PatitentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PatientController {

    @Autowired
    private PatitentService patitentService ;

    @GetMapping("/patients")
   public List<Patient> getAllPatient(){
        return patitentService.getAllPatient();
    }

    @GetMapping("/patient/{id}")
    public Patient getPatientById(@PathVariable int id){
        Patient patient = patitentService.getPatientById(id);

        if(patient == null) throw new RuntimeException("Patient NOT found with ID "+ id);

        return patient;
    }

    @PostMapping("/patient")
    public void createPatient(@RequestBody Patient patient){
        patitentService.createPatient(patient);
    }

    @DeleteMapping("/patient/{id}")
    public void deletePatientById(@PathVariable int id){
        patitentService.deletePatientById(id);
    }


}
