# Hospital Management System 🏥

A Spring Boot–based Hospital Management System that provides RESTful APIs to manage doctors, patients, appointments, and payments.  
This project demonstrates backend development using Java, Spring Boot, and MySQL with a clean layered architecture.

---

## 🚀 Tech Stack

- Java  
- Spring Boot  
- Spring Data JPA  
- REST APIs  
- MySQL  
- Maven  

---

## 📁 Project Structure

com.suraj.HospitalMangementSystem
│
├── controller
│ ├── AppointmentController.java
│ ├── DoctorController.java
│ ├── PatientController.java
│ └── PaymentController.java
│
├── service
│ ├── AppointmentService.java
│ ├── DoctorService.java
│ ├── PatientService.java
│ └── PaymentService.java
│
├── repo
│ ├── AppointmentRepo.java
│ ├── DoctorRepo.java
│ ├── PatientRepo.java
│ └── PaymentRepo.java
│
├── entity
│ ├── Appointment.java
│ ├── Doctor.java
│ ├── Patient.java
│ └── Payment.java
│
└── HospitalMangementSystemApplication.java


---

## ✨ Features

- Doctor Management (Add, View, Update, Delete)
- Patient Management
- Appointment Scheduling
- Payment Management
- RESTful API architecture
- Layered design (Controller → Service → Repository)
- Database integration using Spring Data JPA

---

## 🧠 API Modules

### 👨‍⚕️ Doctor
- Add doctor details
- Fetch doctor list
- Update doctor information
- Delete doctor records

### 🧑‍🤝‍🧑 Patient
- Register patients
- View patient details
- Update patient records

### 📅 Appointment
- Schedule appointments
- View appointments
- Manage appointment records

### 💳 Payment
- Store payment details
- Retrieve payment history

---

## 🗄️ Database Configuration

This project uses **MySQL**.

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

📌 What I Learned from This Project

Designing RESTful APIs using Spring Boot

Implementing layered architecture

Using Spring Data JPA for database operations

Handling multiple entities and relationships

Structuring backend projects professionally

👨‍💻 Author

Suraj Rathod
Computer Science Engineering Student
Java & Spring Boot Backend Developer
