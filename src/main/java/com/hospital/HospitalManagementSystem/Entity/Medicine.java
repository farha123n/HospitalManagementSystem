package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String medicineName;
    private  String dosage;
    private String duration;
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;
}
