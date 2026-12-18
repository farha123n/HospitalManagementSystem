package com.hospital.HospitalManagementSystem.repository;

import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity,Long> {
    Optional<PatientEntity> findByUser_Username(String username);
    Optional<PatientEntity> findByUser(UserEntity user);
}
