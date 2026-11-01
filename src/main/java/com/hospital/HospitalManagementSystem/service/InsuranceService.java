package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.Entity.InsuranceEntity;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.repository.InsuranceRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final  PatientRepository patientRepository;

    @Transactional
    public PatientEntity assignInsurancetopatient(InsuranceEntity insurance, Long patientId){
        PatientEntity patient=patientRepository.findById(patientId).orElseThrow(()->new EntityNotFoundException("Patient not found"));
        patient.setInsurance(insurance);
        return patient;
    }
    @Transactional
    public PatientEntity disassociateInsurance(long patientId){
        PatientEntity patient=patientRepository.findById(patientId).orElseThrow();
       patient.setInsurance(null);
       return patient;
    }
}
