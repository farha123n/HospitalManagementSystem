package com.hospital.HospitalManagementSystem.DtoResponse;

public record DoctorResponse(
        long id,
        String name,
        String specialization,
        String education,
        String phone,
        String imageUrl
) {
}
