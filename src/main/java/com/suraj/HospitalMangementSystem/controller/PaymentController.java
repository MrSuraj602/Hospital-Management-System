package com.suraj.HospitalMangementSystem.controller;

import com.suraj.HospitalMangementSystem.entity.Payment;
import com.suraj.HospitalMangementSystem.service.PaymentService;
import jdk.jfr.Frequency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/payment/{id}")
    public Payment getPaymentById(@PathVariable int id){

        return paymentService.getPaymentById(id);
    }
    @GetMapping("/payments")
    public List<Payment> getAllPayment(){

        return paymentService.getAllPayment();
    }
    @GetMapping("/payment/{patientId}")
    public Payment getPaymentByPatientId(@PathVariable int patientId){
        Payment payment = paymentService.getPaymentByPatientId(patientId);

        if(payment == null) throw new RuntimeException("Payment Not Found");

        return payment;
    }

    @PostMapping("/payment")
    public void createPayment(@RequestBody Payment payment){

        paymentService.createPayment(payment);
    }

    @DeleteMapping("/payment/{id}")
    public void deletePaymentById(@PathVariable int id){

        paymentService.deletePayementById(id);
    }

}
