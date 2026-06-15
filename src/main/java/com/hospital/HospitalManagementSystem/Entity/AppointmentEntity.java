package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;

    private LocalTime time;
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctorEntity;
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patientEntity;
    @Enumerated(EnumType.STRING)
    private AppoinmentStatus status;
}
