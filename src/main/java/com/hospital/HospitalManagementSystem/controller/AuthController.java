package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoResponse.LoginResponseDto;
import com.hospital.HospitalManagementSystem.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponseDto login(){

    }

}
