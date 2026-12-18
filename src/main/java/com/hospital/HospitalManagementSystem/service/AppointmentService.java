package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.Entity.*;
import com.hospital.HospitalManagementSystem.Mapper.AppointmentMapper;
import com.hospital.HospitalManagementSystem.repository.AppointmentRepository;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    @Transactional
    public AppointmentResponse createAppointment(String username, Long doctorId,
                                                 AppointmentRequest request) {

        DoctorEntity doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Doctor not found with id: " + doctorId));

        UserEntity user=userRepository.findByUsername(username).orElseThrow();
        PatientEntity patient = patientRepository.findByUser(user).orElseThrow();


        AppointmentEntity appointment = AppointmentMapper.toEntity(request);
        appointment.setDoctorEntity(doctor);
        appointment.setPatientEntity(patient);

        if (patient.getAppointmentEntities() == null) {
            patient.setAppointmentEntities(new ArrayList<>());
        }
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
