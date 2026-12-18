package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.UserRequest;
import com.hospital.HospitalManagementSystem.DtoResponse.UserResponse;
import com.hospital.HospitalManagementSystem.Entity.Role;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.CustomEditorConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@Service
public class UserService {
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    @Autowired
    private final UserRepository userRepository;

    public UserResponse toResponse(UserEntity user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRoles()
        );
    }

    public UserEntity toEntity(UserRequest request) {
        UserEntity user = new UserEntity();

        user.setUsername(request.username());
        user.setPassword(request.password());
        user.setEmail(request.email());
        user.setRoles(request.role());

        return user;
    }
    public String create_user(UserRequest request){
        UserEntity user=toEntity(request);

        try{
            userRepository.save(user);
            return "User created Successfully";
        } catch (Exception e){
            return "user creation failed because "+e;
        }

    }
    public List<UserResponse> getAllUser() {
        List<UserEntity> users = userRepository.findAll();

        return users.stream()
                .map(user -> toResponse(user))
                .toList();
    }
    public UserResponse getUser(Long id){
        UserEntity user=userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        return toResponse(user);
    }

    public String updateUser(Long id, UserRequest request) {
        UserEntity user = userRepository.findById(id).orElse(null);
        if (user == null) {
            return "User not found";
        }

        if (request.username() != null) user.setUsername(request.username());
        if (request.email() != null)    user.setEmail(request.email());

        // Only change the password if a new one was sent, and encode it
        if (request.password() != null && !request.password().isBlank()) {
            user.setPassword(encoder.encode(request.password()));
        }

        // Only change roles if they were sent, and change the existing set in place
        if (request.role() != null && !request.role().isEmpty()) {
            user.getRoles().clear();
            user.getRoles().addAll(request.role());
        }

        userRepository.save(user);
        return "User updated successfully";
    }
    public String deleteUser(Long id){
        UserEntity userEntity=userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));

        try{
            userRepository.delete(userEntity);
            return "User deleted Successfully";
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public UserEntity register(UserEntity user){
       return userRepository.save(user);
    }

}
