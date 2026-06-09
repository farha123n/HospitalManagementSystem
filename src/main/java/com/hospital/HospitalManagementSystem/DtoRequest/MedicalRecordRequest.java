package com.hospital.HospitalManagementSystem.DtoRequest;

import java.time.LocalDate;

public record MedicalRecordRequest(
        Long doctorId,
        Long patientId,
        String diagnosis,
        String notes,
        LocalDate visitDate
) {
}
