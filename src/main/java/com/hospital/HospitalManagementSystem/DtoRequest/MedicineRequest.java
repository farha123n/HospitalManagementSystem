package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.Prescription;

public record MedicineRequest(

        String medicineName,
        String dosage,
        String duration,
        Long prescriptionId
) {
}
