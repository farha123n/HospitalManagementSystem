package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientEntity {
    @Id

    private long id;
    @NotBlank
    String name;
    Integer age;
    String gender;
    @Column(unique = true)
    String email;
    String phone;

    @ManyToMany(mappedBy = "patients")
    private Set<DoctorEntity> doctors = new HashSet<>();
    @OneToOne
    @MapsId
    private UserEntity user;

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name="insurance_id")
    private  InsuranceEntity insurance;
    @OneToMany(mappedBy = "patientEntity")
    private List<MedicalRecord> medicalRecord;
    @OneToMany(mappedBy = "patientEntity",fetch = FetchType.LAZY,cascade ={ CascadeType.REMOVE},orphanRemoval = true)
    private List<AppointmentEntity> appointmentEntities;
}


