package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.UserRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.UserResponse;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import com.hospital.HospitalManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
    private final UserRepository userRepository;
    public BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    @PostMapping("/")
    public String createUser(@RequestBody UserRequest userRequest){
        return userService.create_user(userRequest);
    }

    @GetMapping("/")
    public List<UserResponse> getAllUser(){
        return userService.getAllUser();
    }
    @GetMapping("/{id}")
    public UserResponse getUserById(@RequestParam Long id){
        return userService.getUser(id);
    }
    @PutMapping("/{id}")
    public String updateUser(@RequestParam Long id,@RequestBody UserRequest userRequest){
        return userService.updateUser(id,userRequest);
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@RequestParam Long id){
        return userService.deleteUser(id);
    }

    @PostMapping("/register")
    public UserEntity register(@RequestBody UserEntity user){
        user.setPassword(encoder.encode(user.getPassword()));
       return userService.register(user);
    }
    @GetMapping("/profile")
    public UserResponse getProfile(Authentication authentication) {

        System.out.println("CONTROLLER EXECUTED");

        String username = authentication.getName();

        UserEntity user = userRepository
                .findByUsername(username)
                .orElseThrow();

        return userService.toResponse(user);
    }
}
