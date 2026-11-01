package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Data
@RequiredArgsConstructor
public class InsuranceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,unique = true,length = 50)
    private String policyNumber;
    @Column(nullable = false,length = 100)
    private String provider;
    @Column(nullable = false)
    private LocalDate validUntil;
    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDate createdAt;
    @OneToOne(mappedBy = "insurance")
    private PatientEntity patient;

}