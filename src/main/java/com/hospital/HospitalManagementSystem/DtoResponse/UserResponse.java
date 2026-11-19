package com.hospital.HospitalManagementSystem.DtoResponse;

import com.hospital.HospitalManagementSystem.Entity.Role;
import lombok.Data;

import java.util.Set;

public record UserResponse(
        Long id,
        String username,
        String email,
         Set<Role> roles
) {
}
