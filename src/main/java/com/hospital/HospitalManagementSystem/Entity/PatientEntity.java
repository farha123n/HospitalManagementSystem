package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NotBlank
    String name;
    Integer age;
    String gender;
    String phone;
    @Email
    String email;
    @ManyToMany(mappedBy = "patientEntity")
    private Set<DoctorEntity> doctors = new HashSet<>();
}


