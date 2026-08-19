package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.DoctorRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.DoctorResponse;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor
public class DoctorController{
  private final  DoctorService doctorService;

  @PostMapping("/{id}")
    public DoctorEntity createDoctorProfile(@RequestParam Long id,@RequestBody DoctorRequest request){
      return doctorService.createDoctor(id,request);
  }
  @GetMapping("/")
    public List<DoctorResponse> getAllDoctorInfo(){
      return doctorService.getAllDoctor();

  }
  @GetMapping("/{id}")
    public DoctorResponse getDoctorInfo(@RequestParam Long id){
      return doctorService.getDoctorsById(id);
  }
  @PutMapping("/{id}")
    public String updateDoctorInfo(@RequestParam Long id,@RequestBody DoctorRequest request){
      return doctorService.UpdateDoctorInfo(id,request);
  }
  @DeleteMapping("/{id}")
    public String deleteADoctorProfile(@RequestParam Long id){
      return doctorService.delete(id);
  }



}
