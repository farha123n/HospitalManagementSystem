package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.MedicalRecordRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.MedicalRecordResponse;
import com.hospital.HospitalManagementSystem.Entity.DoctorEntity;
import com.hospital.HospitalManagementSystem.Entity.MedicalRecord;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Mapper.MedicalRecordMapper;
import com.hospital.HospitalManagementSystem.repository.DoctorRepository;
import com.hospital.HospitalManagementSystem.repository.MedicalRecordRepository;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {
    private final MedicalRecordRepository medicalRecordRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public MedicalRecordResponse createMedicalRecordInfo(MedicalRecordRequest request){
        MedicalRecord medicalRecord=new MedicalRecord();
        medicalRecord= MedicalRecordMapper.toEntity(request);
        DoctorEntity doctor=doctorRepository.findById(request.doctorId()) .orElseThrow(() -> new RuntimeException("Doctor not found"));
        PatientEntity patient=patientRepository.findById(request.patientId()).orElseThrow(()->new RuntimeException("no Patient found"));
        medicalRecord.setDoctorEntity(doctor);
        medicalRecord.setPatientEntity(patient);
        medicalRecordRepository.save(medicalRecord);
        return MedicalRecordMapper.toResponse(medicalRecord);
    }
    public MedicalRecordResponse getById(Long id){
        MedicalRecord medicalRecord=medicalRecordRepository.findById(id).orElseThrow(()->new RuntimeException("no record found"));
        return MedicalRecordMapper.toResponse(medicalRecord);
    }
    public List<MedicalRecordResponse> getAllRecord(){
        List<MedicalRecord> medicalRecords=medicalRecordRepository.findAll();
        return medicalRecords.stream().map(record->MedicalRecordMapper.toResponse(record)).toList();
    }
    public MedicalRecordResponse updateMedicalRecord(Long id,MedicalRecordRequest request){
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));
       DoctorEntity doctor=doctorRepository.findById(request.doctorId()).orElseThrow(()->new RuntimeException("no doctor found"));
       PatientEntity patient=patientRepository.findById(request.patientId()).orElseThrow(()->new RuntimeException("no patient record found"));
       medicalRecord.setPatientEntity(patient);
       medicalRecord.setDoctorEntity(doctor);
       medicalRecord.setNotes(request.notes());
       medicalRecord.setDiagnosis(request.diagnosis());
       medicalRecord.setVisitDate(request.visitDate());
       medicalRecordRepository.save(medicalRecord);
       return MedicalRecordMapper.toResponse(medicalRecord);
    }
    public String deleteRecord(Long id){
        try{
            medicalRecordRepository.deleteById(id);
            return "record deleted successfully";
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
