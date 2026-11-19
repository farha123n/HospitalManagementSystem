package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorEntity {
    @Id

    private Long id;
   private String name;
   @OneToOne
   @MapsId
   @JoinColumn(name = "id")
   private UserEntity user;
    @NotBlank
    private String speciality;
    private String phone;
    private String education;
    @ManyToMany
    @JoinTable(
            name = "doctor_patient",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "patient_id")
    )
    private Set<PatientEntity> patients = new HashSet<>();
    private String imgUrl;

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    @OneToMany(mappedBy = "doctorEntity")
    private List<AppointmentEntity> appointment=new ArrayList<>();
}
