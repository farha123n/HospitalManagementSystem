package com.hospital.HospitalManagementSystem.DtoRequest;

public record PrescriptionRequest(
        Long medicalRecordId,
        String medicineName,
        String dosage,
        String duration
) {
}
