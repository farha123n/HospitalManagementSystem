package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.UserRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.UserResponse;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;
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
}
