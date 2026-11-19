package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.Role;

import java.util.Set;

public record UserRequest(
        String username,
        String password,
        String email,
        Set<Role> role
) {
}
