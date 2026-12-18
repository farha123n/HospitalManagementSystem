package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.DoctorRequest;
import com.hospital.HospitalManagementSystem.DtoRequest.OnBoardRequestDto;
import com.hospital.HospitalManagementSystem.DtoResponse.DoctorResponse;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Entity.Role;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.repository.AppointmentRepository;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@Service
public class DoctorService {
   private final DoctorRepository doctorRepository;
   private  final UserRepository userRepository;
   private final PatientRepository patientRepository;
   private final AppointmentRepository appointmentRepository;
   // Order must match DoctorResponse: id, username, speciality, education, phone, imageUrl
   public DoctorResponse toResponse(DoctorEntity doctor) {
      UserEntity user = doctor.getUser();

      String name = (doctor.getName() != null && !doctor.getName().isBlank())
              ? doctor.getName()
              : (user != null ? user.getUsername() : null);

      String image = (user != null && user.getImageUrl() != null)
              ? user.getImageUrl()
              : doctor.getImgUrl();

      return new DoctorResponse(
              doctor.getId(),
              doctor.getName() != null ? doctor.getName() : doctor.getUser().getUsername(),

              doctor.getSpeciality(),
              doctor.getEducation(),
              doctor.getPhone(),
              image
      );
   }
   public DoctorEntity toEntity(DoctorRequest request) {
      return DoctorEntity.builder()
              .phone(request.phone())
              .speciality(request.speciality())
              .education(request.education())
              .build();



   }
   @Transactional
   public DoctorEntity createDoctor(Long userId, DoctorRequest request) {

      UserEntity user = userRepository.findById(userId)
              .orElseThrow(() -> new RuntimeException("User not found"));

      if (user.getRoles().contains(Role.DOCTOR)) {
         throw new RuntimeException("User is already a doctor");
      }

      PatientEntity patient = patientRepository.findById(userId)
              .orElse(null);

      if (patient != null) {
         user.setPatient(null);
         patientRepository.delete(patient);
         patientRepository.flush();
      }


      System.out.println("DTO education: " + request.education());

      DoctorEntity doctor = toEntity(request);

      System.out.println("Entity education: " + doctor.getEducation());
      doctor.setUser(user);
      doctor.setName(user.getUsername());
      doctor.setImgUrl(user.getImageUrl());
      user.setRoles(Set.of(Role.DOCTOR));

      return doctorRepository.save(doctor);
   }
   public List<DoctorResponse> getAllDoctors() {

      return doctorRepository.findAll()
              .stream()
              .map(this::toResponse)
              .toList();
   }
   public DoctorResponse getDoctorsById(Long id){
      DoctorEntity doctor=doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found"));
      return toResponse(doctor);
   }
   public String UpdateDoctorInfo(Long id,DoctorRequest request){
      DoctorEntity doctor=doctorRepository.findById(id).orElse(null);
      if(doctor==null){
         return "no doctor found";
      }
      // Only overwrite a field when a real value was sent
      if (hasText(request.name()))       doctor.setName(request.name());
      if (hasText(request.speciality())) doctor.setSpeciality(request.speciality());
      if (hasText(request.education()))  doctor.setEducation(request.education());
      if (hasText(request.phone()))      doctor.setPhone(request.phone());

      try{
         doctorRepository.save(doctor);
         return "doctor info updated successfully";
      } catch (Exception e) {
         throw new RuntimeException(e);
      }

   }
   private boolean hasText(String value) {
      return value != null && !value.isBlank();
   }

   @Transactional
   public String delete(Long id) {
      DoctorEntity doctor = doctorRepository.findById(id)
              .orElseThrow(() -> new RuntimeException("Doctor not found"));

      UserEntity user = doctor.getUser();

      // 1. Delete appointments
      appointmentRepository.deleteByDoctorEntity_Id(id);

      // 2. Remove the doctor from each patient (the owning side)
      for (PatientEntity patient : new ArrayList<>(doctor.getPatients())) {
         patient.getDoctors().remove(doctor);
      }
      doctor.getPatients().clear();

      // 3. Break the doctor <-> user link
      if (user != null) {
         user.setDoctor(null);   // only if UserEntity has a doctor field
         doctor.setUser(null);
      }

      doctorRepository.delete(doctor);
      if (user != null) {
         userRepository.delete(user);
      }
      return "Doctor deleted successfully";
   }
   public DoctorEntity onBoard(OnBoardRequestDto onBoardRequestDto){
      UserEntity user=userRepository.findById(onBoardRequestDto.getUserId()).orElseThrow();
      if(doctorRepository.existsById(onBoardRequestDto.getUserId())){
         throw new IllegalArgumentException("doctor already exist");
      }
      user.setRoles(Set.of(Role.DOCTOR));

      userRepository.save(user);
      DoctorEntity doctor=DoctorEntity.builder().
              name(onBoardRequestDto.getName()).
              speciality(onBoardRequestDto.getSpecialization()).
              user(user)

              .build();
      return doctor;
   }
}