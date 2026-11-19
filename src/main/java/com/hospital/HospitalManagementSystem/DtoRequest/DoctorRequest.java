package com.hospital.HospitalManagementSystem.DtoRequest;

public record DoctorRequest(

        String speciality,
        String phone,
        Long userId,
        String education
) {
}
