package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.AppointmentRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.AppointmentResponse;
import com.hospital.HospitalManagementSystem.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/appointment")
public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping("/{id}")
    private AppointmentResponse createAppointment(@PathVariable long id, @RequestBody AppointmentRequest request, Authentication authentication){
        String username=authentication.getName();
        System.out.println("CONTROLLER REACHED");
        System.out.println("Authenticated: " + authentication.isAuthenticated());
        System.out.println("Username: " + authentication.getName());
        System.out.println("Authorities: " + authentication.getAuthorities());
        System.out.println(username);
      return   appointmentService.createAppointment(username,id,request);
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
