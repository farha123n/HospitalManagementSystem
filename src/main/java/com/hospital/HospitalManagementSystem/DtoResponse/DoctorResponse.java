package com.hospital.HospitalManagementSystem.DtoResponse;

public record DoctorResponse(
        Long id,

        String username,
        String speciality,
        String education,
        String phoneNumber,
        String imageUrl
) {
}
