package com.hospital.HospitalManagementSystem.Entity;

import jakarta.persistence.*;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Table(
    name="user",
    indexes = {
            @Index(name="Date_Of_Birth",columnList = "date_of_birth")
    }
)
public class UserEntity implements UserDetails {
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
    @OneToOne(mappedBy = "User_Entity")
    private PatientEntity patient;
    private LocalDate date_of_birth;
    @OneToOne(mappedBy = "User_Entity")
    private DoctorEntity doctor;
    private String imageUrl;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }
}
