package com.suraj.HospitalMangementSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private double amount;
    private String paymentMethod;
    private String paymentstatus;
    private LocalDateTime paymentDate;

    @ManyToOne
    @JoinColumn(name = "patient")
    private Patient patient;

}
