package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("/")
    private AppointmentResponse createAppointment(@RequestBody AppointmentRequest request){
      return   appointmentService.createAppointment(request);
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
