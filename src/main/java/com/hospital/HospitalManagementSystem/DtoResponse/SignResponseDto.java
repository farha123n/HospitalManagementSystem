package com.hospital.HospitalManagementSystem.DtoResponse;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SignResponseDto {
    private long id;
    private String userName;
}
