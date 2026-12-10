package com.hospital.HospitalManagementSystem.DtoRequest;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;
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

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;
}
