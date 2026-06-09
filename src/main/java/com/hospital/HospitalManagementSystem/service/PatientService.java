package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.PatientRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PatientResponse;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Mapper.PatientMapper;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientEntity createPatientInfo(PatientRequest request){
        PatientEntity patient= PatientMapper.toEntity(request);
        return patientRepository.save(patient);
    }
    public PatientResponse getPatientById(Long id){
        PatientEntity patient=patientRepository.findById(id).orElseThrow(() -> new RuntimeException("no patient info found for this id"));
       return PatientMapper.toResponse(patient);
    }
    public List<PatientResponse> getAllPatientInfo(){
        List<PatientEntity> patients=patientRepository.findAll();
        return patients.stream().map(patient->PatientMapper.toResponse(patient)).toList();
    }
    public String updatePatientInfo(Long id,PatientRequest request){
        PatientEntity patient=patientRepository.findById(id).orElseThrow(()->new RuntimeException("no patient info found for this id"));
        patient.setName(request.name());
        patient.setAge(request.age());
        patient.setPhone(request.phone());
        patient.setEmail(request.email());
        patient.setGender(request.gender());
        try{

            patientRepository.save(patient);
            return "Patient info updated";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public String deletePatientInfoById(Long id){
       try{
           patientRepository.deleteById(id);
           return "Patient info deleted successfully";
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
    
}
