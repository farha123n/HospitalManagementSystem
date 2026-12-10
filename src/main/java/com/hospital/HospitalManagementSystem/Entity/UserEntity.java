package com.hospital.HospitalManagementSystem.Entity;

import com.hospital.HospitalManagementSystem.Security.RolePermissionMapping;
import jakarta.persistence.*;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.security.AuthProvider;
import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    @Builder.Default
    private Set<Role> roles = new HashSet<>();
    @OneToOne(mappedBy = "user")
    private PatientEntity patient;
    private LocalDate date_of_birth;
    @OneToOne(mappedBy = "user")
    private DoctorEntity doctor;
    private String imageUrl;


    public String getImageUrl() {
        return imageUrl;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        System.out.println("Username: " + username);
        System.out.println("Roles from database: " + roles);

        Set<GrantedAuthority> authorities = new HashSet<>();

        roles.forEach(role -> {

            authorities.addAll(
                    RolePermissionMapping.getAuthoritiesForRole(role)
            );

            authorities.add(
                    new SimpleGrantedAuthority("ROLE_" + role.name())
            );
        });

        System.out.println("Final authorities: " + authorities);

        return authorities;
    }




}