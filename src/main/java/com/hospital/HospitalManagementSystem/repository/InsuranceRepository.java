package com.hospital.HospitalManagementSystem.repository;

import com.hospital.HospitalManagementSystem.Entity.InsuranceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<InsuranceEntity,Long> {
}
