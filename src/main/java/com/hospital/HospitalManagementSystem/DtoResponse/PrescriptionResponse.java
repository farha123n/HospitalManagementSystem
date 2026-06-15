package com.hospital.HospitalManagementSystem.DtoResponse;

import com.hospital.HospitalManagementSystem.Entity.MedicalRecord;
import com.hospital.HospitalManagementSystem.Entity.Medicine;

import java.util.List;

public record PrescriptionResponse(
        Long id,
        MedicalRecord medicalRecord,
        List<Medicine> medicines
) {
}
