package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
     @NotBlank
    private String username;
     @NotBlank
    private String password;
    @Email
    private String email;
    @Enumerated(EnumType.STRING)
    private Role role;
}
