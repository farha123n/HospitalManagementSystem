package com.hospital.HospitalManagementSystem.DtoRequest;

public record DoctorRequest(
         String name,
        String speciality,
        String phone,
        Long userId,
        String education,
         String img
) {
}
