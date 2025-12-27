package com.suraj.HospitalMangementSystem.controller;

import com.suraj.HospitalMangementSystem.entity.Appointment;
import com.suraj.HospitalMangementSystem.service.AppointmentSevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AppointmentController {

    @Autowired
    private AppointmentSevice appointmentSevice;


    @GetMapping("/appointments")
    public List<Appointment> getAllAppointments(){

        return appointmentSevice.getAllAppointments();
    }

    @GetMapping("/appointment/{id}")
    public Appointment getAppointment(@PathVariable int id){

        Appointment appointment = appointmentSevice.getAppointment(id);

        if(appointment == null){
            throw new RuntimeException("Appointment is NOT Found with id "+id);
        }
        return appointment;
    }

    @PostMapping("/appointment")
    public void createAppointment(@RequestBody Appointment appointment){
        appointmentSevice.createAppointment(appointment);
    }

    @DeleteMapping("/appointment/{id}")
    public void deleteAppointmentById(@PathVariable int id){

        appointmentSevice.deleteAppointmentById(id);
    }
}
