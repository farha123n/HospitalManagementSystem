package com.hospital.HospitalManagementSystem.DtoRequest;

import lombok.Data;

@Data
public class SignUpRequestDto {
    private String username;
    private String password;
    private String email;
    private String imageUrl;
    private String gender;
    private int age;
    private String phone;
}
