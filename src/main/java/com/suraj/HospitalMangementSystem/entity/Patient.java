package com.suraj.HospitalMangementSystem.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String address;
    private String gender;
    private int age;
    private long phoneNumber;

    @CreationTimestamp
    private LocalDate addmissionDate;

    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)
    private List<Payment> payment;

    @OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)
    private List<Appointment> appointment;
}
