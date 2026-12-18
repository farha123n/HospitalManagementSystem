package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class MedicalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String diagnosis;

    private String notes;
    @NotBlank
    private LocalDate visitDate;
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private  DoctorEntity doctorEntity;
    @ManyToOne
    @JoinColumn(name = "patient_id",nullable = false)
    private PatientEntity patientEntity;
    @OneToOne(mappedBy = "medicalRecord", cascade = CascadeType.ALL)
    private Prescription prescription;


}
