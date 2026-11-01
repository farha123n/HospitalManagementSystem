package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.PatientRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PatientResponse;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/patient")
@RequiredArgsConstructor
@RestController
public class PatientController {
    private final PatientService patientService;

    @PostMapping("/")
    public PatientEntity createPatientProfile(@RequestBody PatientRequest request,@RequestParam  long id){
        return patientService.createPatientInfo(request,id);
    }
    @GetMapping("/")
    public List<PatientResponse> getAllPatientInfo(){
        return patientService.getAllPatientInfo();
    }
    @GetMapping("/{id}")
    public PatientResponse getPatientInfoById(@RequestParam Long id){
        return patientService.getPatientById(id);
    }
    @PutMapping("/{id}")
    public String updatePatientInfo(@RequestParam Long id,@RequestBody PatientRequest request){
        return patientService.updatePatientInfo(id,request);
    }
    @DeleteMapping("/{id}")
    public String deletePatientInfoById(@RequestParam Long id)
    {
        return patientService.deletePatientInfoById(id);
    }

}
