package com.hospital.HospitalManagementSystem.Mapper;

import com.hospital.HospitalManagementSystem.DtoRequest.MedicineRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.MedicineResponse;
import com.hospital.HospitalManagementSystem.Entity.Medicine;

public class MedicineMapper {
    public static Medicine toEntity(MedicineRequest request){
        Medicine medicine=new Medicine();
        medicine.setMedicineName(request.medicineName());
        medicine.setDuration(request.duration());
        medicine.setDosage(request.dosage());

        return medicine;
    }
    public static MedicineResponse toResponse(Medicine medicine){
        return new MedicineResponse(
                medicine.getId(),
                medicine.getMedicineName(),
                medicine.getDosage(),
                medicine.getDuration(),
                medicine.getPrescription().getId()
        );
    }

}
