package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.OnBoardRequestDto;
import com.hospital.HospitalManagementSystem.DtoResponse.DoctorResponse;
import com.hospital.HospitalManagementSystem.DtoResponse.PatientResponse;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import com.hospital.HospitalManagementSystem.service.DoctorService;
import com.hospital.HospitalManagementSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final PatientRepository patientRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;

//    @GetMapping("/patient")
//    public ResponseEntity<PatientResponse> getAllPatient(
//            @RequestParam(value="page",defaultValue = "0") Integer pagenumber,
//            @RequestParam(value = "size",defaultValue = "10") Integer pageSize
//    ){
//       UserEntity user= (UserEntity) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//       return ResponseEntity.ok(patientService.getAllPatientInfo(pagenumber,pageSize))
//    }
    @PostMapping("/onBoardNewDoctor")
    public ResponseEntity<DoctorEntity> onBoardNewDoctor(@RequestBody OnBoardRequestDto onBoard){
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.onBoard(onBoard));
    }
}
