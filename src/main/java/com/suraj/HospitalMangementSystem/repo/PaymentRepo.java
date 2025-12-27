package com.suraj.HospitalMangementSystem.repo;

import com.suraj.HospitalMangementSystem.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface PaymentRepo extends JpaRepository<Payment,Integer> {

    Optional<Payment> findByPatientId(int patientId);
}
