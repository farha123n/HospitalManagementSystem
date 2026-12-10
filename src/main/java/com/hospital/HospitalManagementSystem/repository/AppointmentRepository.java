package com.hospital.HospitalManagementSystem.repository;

import com.hospital.HospitalManagementSystem.Entity.AppoinmentStatus;
import com.hospital.HospitalManagementSystem.Entity.AppointmentEntity;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity,Long> {
    List<AppointmentEntity> findByDoctorEntity_Id(Long doctorId);
    List<AppointmentEntity> findByPatientEntity_Id(Long patientId);

    // Find appointments by status
    List<AppointmentEntity> findByStatus(AppoinmentStatus status);

    // Find appointments by doctor and status
    List<AppointmentEntity> findByDoctorEntity_IdAndStatus(
            Long doctorId,
            AppoinmentStatus status
    );
    void deleteByDoctorEntity_Id(Long doctorId);


}
