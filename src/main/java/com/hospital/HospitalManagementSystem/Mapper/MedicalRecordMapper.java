package com.hospital.HospitalManagementSystem.Mapper;

import com.hospital.HospitalManagementSystem.DtoRequest.MedicalRecordRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.MedicalRecordResponse;
import com.hospital.HospitalManagementSystem.Entity.MedicalRecord;

public class MedicalRecordMapper {

    public static MedicalRecord toEntity(MedicalRecordRequest request) {

        MedicalRecord record = new MedicalRecord();

        record.setDiagnosis(request.diagnosis());
        record.setNotes(request.notes());
        record.setVisitDate(request.visitDate());

        return record;
    }

    public static MedicalRecordResponse toResponse(MedicalRecord record) {

        return new MedicalRecordResponse(
                record.getId(),
                record.getDiagnosis(),
                record.getNotes(),
                record.getVisitDate(),
                record.getDoctorEntity().getName(),
                record.getPatientEntity().getName()
        );
    }
}
