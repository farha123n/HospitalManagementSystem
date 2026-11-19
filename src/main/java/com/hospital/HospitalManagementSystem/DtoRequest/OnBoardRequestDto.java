package com.hospital.HospitalManagementSystem.DtoRequest;

import lombok.Data;

@Data
public class OnBoardRequestDto {
    private long userId;
    private String specialization;
    private String name;
}
