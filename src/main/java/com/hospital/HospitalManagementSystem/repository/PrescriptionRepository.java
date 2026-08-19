package com.hospital.HospitalManagementSystem.repository;

import com.hospital.HospitalManagementSystem.Entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {
    Optional<Prescription> findByMedicalRecordId(Long medicalRecordId);
    List<Prescription> findByMedicalRecordPatientEntityName(String name);
}
