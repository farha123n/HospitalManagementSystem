package com.hospital.HospitalManagementSystem.controller;


import com.hospital.HospitalManagementSystem.DtoRequest.MedicalRecordRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.MedicalRecordResponse;
import com.hospital.HospitalManagementSystem.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicalRecord")
@RequiredArgsConstructor
public class MedicalRecordController {
   private final  MedicalRecordService medicalRecordService;

   @PostMapping("/")
    public MedicalRecordResponse createRecord(@RequestBody MedicalRecordRequest request){
       return medicalRecordService.createMedicalRecordInfo(request);
   }
   @GetMapping("/{id}")
    public MedicalRecordResponse getMedicalRecordById(@RequestParam Long id){
       return medicalRecordService.getById(id);
   }
   @GetMapping("/")
   public  List<MedicalRecordResponse> getAllMedicalRecord(){
       return  medicalRecordService.getAllRecord();
   }
   @PutMapping("/{id}")
    public MedicalRecordResponse updateMedicalRecordInfo(@RequestParam Long id,@RequestBody MedicalRecordRequest request)
   {
       return medicalRecordService.updateMedicalRecord(id,request);

   }
   @DeleteMapping("/{id}")
    public String deleteRecordById(@RequestParam Long id){
       return medicalRecordService.deleteRecord(id);
   }


}
