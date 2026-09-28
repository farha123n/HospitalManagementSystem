package com.hospital.HospitalManagementSystem.DtoRequest;

import com.hospital.HospitalManagementSystem.Entity.AppoinmentStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentRequest(
        Long doctorId,
        Long patientId,
        LocalDate date,
        LocalTime time,
        AppoinmentStatus status
) {
}
