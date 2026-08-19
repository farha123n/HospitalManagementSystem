package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.MedicalRecordRequest;
import com.hospital.HospitalManagementSystem.DtoRequest.PrescriptionRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.PrescriptionResponse;
import com.hospital.HospitalManagementSystem.Entity.MedicalRecord;
import com.hospital.HospitalManagementSystem.Entity.Medicine;
import com.hospital.HospitalManagementSystem.Entity.Prescription;
import com.hospital.HospitalManagementSystem.Mapper.PrescriptionMapper;
import com.hospital.HospitalManagementSystem.repository.MedicalRecordRepository;
import com.hospital.HospitalManagementSystem.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PrescriptionService {
  private final PrescriptionRepository prescriptionRepository;
  private final MedicalRecordRepository medicalRecordRepository;
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {

        // 1. Find medical record
        MedicalRecord record = medicalRecordRepository.findById(request.medicalRecord().getId())
                .orElseThrow(() -> new RuntimeException("Medical record not found"));

        // 2. Create prescription
        Prescription prescription = new Prescription();
        prescription.setMedicalRecord(record);

        // 3. Convert medicine DTOs → entities
        List<Medicine> medicines = request.medicines()
                .stream()
                .map(m -> {
                    Medicine medicine = new Medicine();
                    medicine.setMedicineName(m.getMedicineName());
                    medicine.setDosage(m.getDosage());
                    medicine.setDuration(m.getDuration());

                    // IMPORTANT: set parent
                    medicine.setPrescription(prescription);

                    return medicine;
                })
                .toList();

        // 4. attach medicines to prescription
        prescription.setMedicines(medicines);

        // 5. save (cascade saves medicines)
        Prescription saved = prescriptionRepository.save(prescription);

        return PrescriptionMapper.toResponse(prescription);
    }
    public PrescriptionResponse getPrescriptionInfoById(Long id){
        Prescription prescription=prescriptionRepository.findById(id).orElseThrow(()->new RuntimeException("no info found!"));
        return PrescriptionMapper.toResponse(prescription);
    }
    public List<PrescriptionResponse> getAllPrescriptionInfo(){
        List<Prescription> prescriptions=prescriptionRepository.findAll();
        return prescriptions.stream().map(prescription -> PrescriptionMapper.toResponse(prescription)).toList();
    }
    public List<PrescriptionResponse> getPrescriptionByPatientName(String name){

        List<Prescription> prescriptions =
                prescriptionRepository.findByMedicalRecordPatientEntityName(name);

        return prescriptions.stream()
                .map(PrescriptionMapper::toResponse)
                .toList();
    }
    public String deletePrescriptionInfo(Long id){
        try{
            prescriptionRepository.deleteById(id);
            return "prescription deleted successfully";
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }



}
