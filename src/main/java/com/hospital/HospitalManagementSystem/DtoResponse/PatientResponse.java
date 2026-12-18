package com.hospital.HospitalManagementSystem.DtoResponse;

public record PatientResponse(
        Long id,
        String name,
        Integer age,
        String gender,
        String phone,
        String email
) {
}
