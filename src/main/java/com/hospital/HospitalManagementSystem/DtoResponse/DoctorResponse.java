package com.hospital.HospitalManagementSystem.DtoResponse;

public record DoctorResponse(
        Long id,
        String name,
        String speciality,
        String phone
) {
}
