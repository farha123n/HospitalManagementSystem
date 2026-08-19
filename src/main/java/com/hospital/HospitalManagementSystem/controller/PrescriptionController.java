package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.PrescriptionRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PrescriptionResponse;
import com.hospital.HospitalManagementSystem.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/prescription")
public class PrescriptionController {
    public final PrescriptionService prescriptionService;

    @PostMapping("/")
    public PrescriptionResponse createPrescription(@RequestBody PrescriptionRequest request){
        return prescriptionService.createPrescription(request);
    }
    @GetMapping("/{id}")
    public PrescriptionResponse getPrescriptionInfo(@RequestParam Long id){
      return  prescriptionService.getPrescriptionInfoById(id);
    }
    @GetMapping("/")
    public List<PrescriptionResponse> getAllPrescriptionInfo(){
        return prescriptionService.getAllPrescriptionInfo();
    }
    @GetMapping("/{name}")
    public List<PrescriptionResponse> getPrescriptionThoughPatientName(@RequestParam String name)
    {
      return  prescriptionService.getPrescriptionByPatientName(name);
    }
    @DeleteMapping("/{id}")
    public String deletePrescriptionInfo(@RequestParam Long id){
        return prescriptionService.deletePrescriptionInfo(id);
    }

}
