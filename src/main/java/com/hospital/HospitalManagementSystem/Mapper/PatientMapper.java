package com.hospital.HospitalManagementSystem.Mapper;

import com.hospital.HospitalManagementSystem.DtoRequest.PatientRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PatientResponse;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;

public class PatientMapper {
    public static PatientEntity toEntity(PatientRequest request) {
        PatientEntity patient = new PatientEntity();

        patient.setName(request.name());
        patient.setAge(request.age());
        patient.setGender(request.gender());
        patient.setPhone(request.phone());
        patient.setEmail(request.email());

        return patient;
    }

    public static PatientResponse toResponse(PatientEntity patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getName(),
                patient.getAge(),
                patient.getGender(),
                patient.getPhone(),
                patient.getEmail()
        );
    }
}
