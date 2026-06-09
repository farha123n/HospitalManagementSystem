package com.hospital.HospitalManagementSystem.DtoRequest;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PatientRequest(
      @NotBlank String name,
        Integer age,
        String gender,
        String phone,
      @Email String email) {

}
