package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
public class DoctorEntity {
    @Id

    private Long id;
   private String name;
    @NotBlank
    private String speciality;
    private String phone;
    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
    @ManyToMany
    @JoinTable(
            name = "doctor_patient",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "patient_id")
    )
    private Set<PatientEntity> patients = new HashSet<>();

    @OneToMany(mappedBy = "doctorEntity")
    private List<AppointmentEntity> appointment=new ArrayList<>();
}
