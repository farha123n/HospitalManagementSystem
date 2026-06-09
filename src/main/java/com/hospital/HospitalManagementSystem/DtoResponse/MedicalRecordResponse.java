package com.hospital.HospitalManagementSystem.DtoResponse;

import java.time.LocalDate;

public record MedicalRecordResponse(
        Long id,
        String diagnosis,
        String notes,
        LocalDate visitDate,
        String doctorName,
        String patientName
) {
}
