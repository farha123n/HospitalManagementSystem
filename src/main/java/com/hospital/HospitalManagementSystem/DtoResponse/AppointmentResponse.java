package com.hospital.HospitalManagementSystem.DtoResponse;

import java.time.LocalDate;
import java.time.LocalTime;

public record AppointmentResponse(
        Long id,
        LocalDate date,
        LocalTime time,
        String doctorName,
        String patientName,
        String status
) {
}
