package com.hospital.HospitalManagementSystem.DtoResponse;

public record PrescriptionResponse(
        Long id,
        String medicineName,
        String dosage,
        String duration,
        String doctorName,
        String patientName
) {
}
