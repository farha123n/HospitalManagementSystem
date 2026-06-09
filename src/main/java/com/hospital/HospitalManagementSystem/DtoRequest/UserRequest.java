package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.Role;

public record UserRequest(
        String username,
        String password,
        String email,
        Role role
) {
}
