package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.LoginRequestDto;
import com.hospital.HospitalManagementSystem.DtoRequest.SignUpDto;
import com.hospital.HospitalManagementSystem.DtoRequest.SignUpRequestDto;
import com.hospital.HospitalManagementSystem.DtoResponse.LoginResponseDto;
import com.hospital.HospitalManagementSystem.DtoResponse.SignResponseDto;
import com.hospital.HospitalManagementSystem.service.AuthService;
import com.hospital.HospitalManagementSystem.service.CustomerUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        System.out.println("login");
        return ResponseEntity.ok(authService.login(loginRequestDto));


    }
    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<SignResponseDto> signUp(
            @ModelAttribute SignUpRequestDto signRequestDto,
            @RequestParam("image") MultipartFile image
    ) {

        System.out.println("REGISTER CONTROLLER REACHED");

        return ResponseEntity.ok(
                authService.signUp(signRequestDto, image)
        );
    }

}
