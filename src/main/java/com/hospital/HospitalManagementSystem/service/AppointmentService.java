package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.Entity.AppoinmentStatus;
import com.hospital.HospitalManagementSystem.Entity.AppointmentEntity;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Mapper.AppointmentMapper;
import com.hospital.HospitalManagementSystem.repository.AppointmentRepository;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    @Transactional
    public AppointmentResponse createAppointment(String username,long d_id,AppointmentRequest request) {

        DoctorEntity doctor = doctorRepository.findById(d_id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        PatientEntity patient = patientRepository.findByName(username)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        AppointmentEntity appointment = AppointmentMapper.toEntity(request);
        System.out.println(doctor.getName());
        appointment.setDoctorEntity(doctor);
        appointment.setPatientEntity(patient);
          patient.getAppointmentEntities().add(appointment);
        AppointmentEntity saved = appointmentRepository.save(appointment);

        return AppointmentMapper.toResponse(saved);
    }
    @Transactional
    public AppointmentEntity reAssignAppointment(long appointmentId,long doctorId){
        AppointmentEntity appointment=appointmentRepository.findById(appointmentId).orElseThrow();
        DoctorEntity doctor=doctorRepository.findById(doctorId).orElseThrow();
        appointment.setDoctorEntity(doctor);
        doctor.getAppointment().add(appointment);
        return appointment;
    }
    public List<AppointmentResponse> getAllAppointment(){
        List<AppointmentEntity> appointmentEntities=appointmentRepository.findAll();
        return appointmentEntities.stream().map(entity->AppointmentMapper.toResponse(entity)).toList();
    }
    public AppointmentResponse getAppointmentsById(Long id){
        AppointmentEntity entity=appointmentRepository.findById(id).orElseThrow(()->new RuntimeException("No appointment found"));
        return AppointmentMapper.toResponse(entity);
    }
    public String updateAppointmentInfo(Long id,AppointmentRequest request) {
        AppointmentEntity entity = appointmentRepository.findById(id).orElseThrow(() -> new RuntimeException("No appointment found"));

        DoctorEntity doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        PatientEntity patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        entity.setDoctorEntity(doctor);
        entity.setPatientEntity(patient);
         entity.setStatus(AppoinmentStatus.SCHEDULED);
         entity.setTime(request.time());
         entity.setDate(request.date());
        appointmentRepository.save(entity);

        return "Appointment updated successfully";

    }
    public String deleteAppointment(Long id){
        try{
            appointmentRepository.deleteById(id);
            return "appointment deleted successfully";
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
    public List<AppointmentEntity> getDoctorThroughId(long id){
        List<AppointmentEntity> appointmentEntities=appointmentRepository.findByDoctorEntity_Id(id);
        return appointmentEntities;

    }

}
