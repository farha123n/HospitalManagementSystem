package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.DoctorRequest;
import com.hospital.HospitalManagementSystem.DtoRequest.UserRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.DoctorResponse;
import com.hospital.HospitalManagementSystem.DtoResponse.UserResponse;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class DoctorService {
   private final DoctorRepository doctorRepository;
   private  final UserRepository userRepository;
   public DoctorResponse toResponse(DoctorEntity doctor) {
      return new DoctorResponse(
              doctor.getId(),
              doctor.getName(),
              doctor.getSpeciality(),
              doctor.getPhone()
      );
   }
   public DoctorEntity toEntity(DoctorRequest request) {
      DoctorEntity doctor = new DoctorEntity();

      doctor.setName(request.name());
      doctor.setPhone(request.phone());
      doctor.setSpeciality(request.speciality());


      return doctor;
   }
   public DoctorEntity createDoctor(Long userId,DoctorRequest request){
      UserEntity user = userRepository.findById(userId)
              .orElseThrow(() -> new RuntimeException("User not found"));
      DoctorEntity doctor = toEntity(request);
      doctor.setUser(user);
      doctor.setName(user.getUsername());
    return  doctorRepository.save(doctor);
   }
   public List<DoctorResponse> getAllDoctor(){
      List<DoctorEntity> doctors=doctorRepository.findAll();
      return  doctors.stream().map(doctor->toResponse(doctor)).toList();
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
      doctor.setName(request.name());
      doctor.setSpeciality(request.speciality());
      doctor.setPhone(request.phone());
      try{
         doctorRepository.save(doctor);
         return "doctor info updated successfully";
      } catch (Exception e) {
         throw new RuntimeException(e);
      }

   }
   public String delete(Long id){
      try{
         doctorRepository.deleteById(id);
         return "This doctor info deleted successfully";
      } catch (Exception e) {
         throw new RuntimeException(e);
      }
   }
}
