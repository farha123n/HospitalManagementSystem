package com.hospital.HospitalManagementSystem.DtoResponse;

import com.hospital.HospitalManagementSystem.Entity.Role;

public record UserResponse(
        Long id,
        String username,
        String email,
        Role role
) {
}
