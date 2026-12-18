package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("/{doctorId}")
    public ResponseEntity<AppointmentResponse> createAppointment(
            @PathVariable Long doctorId,
            @RequestBody AppointmentRequest request,
            Authentication authentication) {

        String username = authentication.getName();
        System.out.println("Logged-in user: [" + username + "]");
        System.out.println("Authorities: " + authentication.getAuthorities());

        AppointmentResponse response =
                appointmentService.createAppointment(username, doctorId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentService.getAllAppointment();
    }
    @GetMapping("/{id}")
    public AppointmentResponse getAppointmentById(@ RequestParam Long id){
        return appointmentService.getAppointmentsById(id);
    }
    @PutMapping("/{id}")
    public String updateAppointmentInfo(@RequestParam Long id,@RequestBody AppointmentRequest request){
        return appointmentService.updateAppointmentInfo(id,request);
    }
    @DeleteMapping("/{id}")
    public String deleteAppointment(@RequestParam Long id){
        return appointmentService.deleteAppointment(id);
    }
}
