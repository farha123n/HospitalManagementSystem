package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.MedicalRecord;
import com.hospital.HospitalManagementSystem.Entity.Medicine;

import java.util.List;

public record PrescriptionRequest(
        MedicalRecord medicalRecord,
        List<Medicine> medicines
) {

}
