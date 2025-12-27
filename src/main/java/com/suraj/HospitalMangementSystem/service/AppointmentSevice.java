package com.suraj.HospitalMangementSystem.service;

import com.suraj.HospitalMangementSystem.entity.Appointment;
import com.suraj.HospitalMangementSystem.repo.AppointmentRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentSevice {

    private final AppointmentRepo appointmentRepo;
    public AppointmentSevice(AppointmentRepo appointmentRepo){

        this.appointmentRepo = appointmentRepo;
    }


    public List<Appointment> getAllAppointments() {

        return appointmentRepo.findAll();
    }

    public Appointment getAppointment(int id) {

        return appointmentRepo.findById(id).orElse(null);
    }

    public void createAppointment(Appointment appointment) {

        appointmentRepo.save(appointment);
    }

    public void deleteAppointmentById(int id) {

        appointmentRepo.deleteById(id);
    }
}
