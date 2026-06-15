package com.hospital.HospitalManagementSystem.DtoResponse;

public record MedicineResponse(
        Long id,
        String medicineName,
        String dosage,
        String duration,
        Long prescriptionId

) {
}
