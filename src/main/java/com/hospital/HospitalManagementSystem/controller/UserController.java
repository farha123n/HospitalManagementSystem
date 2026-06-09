package com.hospital.HospitalManagementSystem.controller;

import com.hospital.HospitalManagementSystem.DtoRequest.UserRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.UserResponse;
import com.hospital.HospitalManagementSystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    @PostMapping("/")
    public String createUser(UserRequest userRequest){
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
    public String updateUser(@RequestParam Long id, UserRequest userRequest){
        return userService.updateUser(id,userRequest);
    }
    @DeleteMapping("/{id}")
    public String deleteUser(@RequestParam Long id){
        return userService.deleteUser(id);
    }
}
