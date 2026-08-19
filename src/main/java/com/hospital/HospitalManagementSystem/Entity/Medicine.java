package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Medicine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public  String medicineName;
    public String dosage;
    public String duration;
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;
}
