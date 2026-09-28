package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.Role;
import lombok.Data;

@Data
public class SignUpDto {
    private long id;
    private String username;
    private String email;
    private String  password;
    private Role role;
}
