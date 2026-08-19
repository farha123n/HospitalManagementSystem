package com.hospital.HospitalManagementSystem.DtoResponse;

import lombok.Data;

@Data
public class LoginResponseDto {
    String jwt;
    Long id;
}
