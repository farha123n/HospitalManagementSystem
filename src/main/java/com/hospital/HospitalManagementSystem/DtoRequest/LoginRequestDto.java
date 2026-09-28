package com.hospital.HospitalManagementSystem.DtoRequest;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
