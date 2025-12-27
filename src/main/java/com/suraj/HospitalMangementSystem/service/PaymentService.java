package com.suraj.HospitalMangementSystem.service;

import com.suraj.HospitalMangementSystem.entity.Payment;
import com.suraj.HospitalMangementSystem.repo.PaymentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepo paymentRepo;


    public List<Payment> getAllPayment(){

        return paymentRepo.findAll();
    }

    public Payment getPaymentById(int id) {

        return paymentRepo.findById(id).orElse(null);
    }

    public Payment getPaymentByPatientId(int patientId) {

        return paymentRepo.findByPatientId(patientId).orElse(null);
    }

    public void createPayment(Payment payment) {

        paymentRepo.save(payment);
    }

    public void deletePayementById(int id) {

        paymentRepo.deleteById(id);
    }
}
