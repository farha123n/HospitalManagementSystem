package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.DoctorRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.DoctorResponse;
import com.hospital.HospitalManagementSystem.Entity.AppointmentEntity;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.service.AppointmentService;
import com.hospital.HospitalManagementSystem.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/d")
@RequiredArgsConstructor
public class DoctorController{
  private final  DoctorService doctorService;
 private final AppointmentService appointmentService;
  @PostMapping("/admin/d/{id}")
    public DoctorEntity createDoctorProfile(@PathVariable long id,@RequestBody DoctorRequest request){
      System.out.println("doctor reached");
      return doctorService.createDoctor(id,request);
  }
  @GetMapping("/doctor")
  List<DoctorResponse> getAllDoctor(){
   return doctorService.getAllDoctors();
  }
    @GetMapping("/admin/doctor")
    List<DoctorResponse> getAllDoctors(){
        return doctorService.getAllDoctors();
    }
  @GetMapping("/appointment")
    public List<AppointmentEntity> getAllDoctorInfo(){
    UserEntity user= (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
      return appointmentService.getDoctorThroughId(user.getId());

  }
  @GetMapping("/{id}")
    public DoctorResponse getDoctorInfo(@PathVariable Long id){
      return doctorService.getDoctorsById(id);
  }
  @PutMapping("/admin/{id}")
    public String updateDoctorInfo(@PathVariable Long id,@RequestBody DoctorRequest request){
      return doctorService.UpdateDoctorInfo(id,request);
  }
  @DeleteMapping("/admin/{id}")
    public String deleteADoctorProfile(@PathVariable Long id){
      System.out.println("delete reached");
      return doctorService.delete(id);
  }



}
