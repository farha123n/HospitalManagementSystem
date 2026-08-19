package com.hospital.HospitalManagementSystem.Mapper;

import com.hospital.HospitalManagementSystem.DtoRequest.PrescriptionRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PrescriptionResponse;
import com.hospital.HospitalManagementSystem.Entity.Prescription;

public class PrescriptionMapper {
    public static Prescription toEntity(PrescriptionRequest request){
        Prescription prescription=new Prescription();
        prescription.setMedicines(request.medicines());
        prescription.setMedicalRecord(request.medicalRecord());
        return prescription;
    }
    public static PrescriptionResponse toResponse(Prescription prescription){
        return new PrescriptionResponse(
                prescription.getId(),
                prescription.getMedicalRecord(),
                prescription.getMedicines()
        );
    }
    }

