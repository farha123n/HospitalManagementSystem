package com.hospital.HospitalManagementSystem.Mapper;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.Entity.AppointmentEntity;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AppointmentMapper {



    public static AppointmentEntity toEntity(AppointmentRequest request){
        AppointmentEntity appoinmentEntity=new AppointmentEntity();
        appoinmentEntity.setStatus(request.status());
        appoinmentEntity.setDate(request.date());
        appoinmentEntity.setTime(request.time());

        return appoinmentEntity;
    }
    public static AppointmentResponse toResponse(AppointmentEntity appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getDate(),
                appointment.getTime(),


                appointment.getDoctorEntity().getName(),
                appointment.getPatientEntity().getName(),
                appointment.getStatus()

        );
    }
}
