package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.PatientRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PatientResponse;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.Mapper.PatientMapper;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;
    public PatientEntity createPatientInfo(PatientRequest request, long userId){
        PatientEntity patient= PatientMapper.toEntity(request);
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        patient.setUser(user);
        patient.setName(user.getUsername());
        patient.setEmail(user.getEmail());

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
