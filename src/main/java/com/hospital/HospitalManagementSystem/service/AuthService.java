package com.hospital.HospitalManagementSystem.service;

import com.hospital.HospitalManagementSystem.DtoRequest.LoginRequestDto;
import com.hospital.HospitalManagementSystem.DtoRequest.SignUpDto;
import com.hospital.HospitalManagementSystem.DtoRequest.SignUpRequestDto;
import com.hospital.HospitalManagementSystem.DtoResponse.LoginResponseDto;
import com.hospital.HospitalManagementSystem.DtoResponse.SignResponseDto;
import com.hospital.HospitalManagementSystem.Entity.PatientEntity;
import com.hospital.HospitalManagementSystem.Entity.Role;
import com.hospital.HospitalManagementSystem.Entity.UserEntity;
import com.hospital.HospitalManagementSystem.Entity.UserPrincipal;
import com.hospital.HospitalManagementSystem.Security.AuthUtil;
import com.hospital.HospitalManagementSystem.repository.PatientRepository;
import com.hospital.HospitalManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
   private final AuthUtil authUtil;
    private final PasswordEncoder passwordEncoder;
    private final PatientRepository patientRepository;
   @Autowired
   UserRepository userRepository;
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                      loginRequestDto.getUsername(),
                      loginRequestDto.getPassword()
                )
        );
        UserPrincipal principal =
                (UserPrincipal) authentication.getPrincipal();

        UserEntity userEntity = principal.getUser();
        String token= authUtil.generateAccessToken(userEntity);
        return new LoginResponseDto(token,userEntity.getId());
    }

    public SignResponseDto signUp(  SignUpRequestDto signRequestDto,
                                    MultipartFile image) {
        UserEntity user=userRepository.findByUsername(signRequestDto.getUsername()).orElse(null);
        if(user!=null){
            throw new IllegalArgumentException("user already exists");

        }

        String imageUrl = null;
        try {

            if (image != null && !image.isEmpty()) {

                // 1. Create upload directory
                Path uploadPath = Paths.get("uploads/profile-images");

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                // 2. Get original filename
                String originalFileName = image.getOriginalFilename();

                // 3. Generate unique filename
                String fileName = UUID.randomUUID() + "_" + originalFileName;

                // 4. Create complete file path
                Path filePath = uploadPath.resolve(fileName);

                // 5. Save the actual image
                Files.copy(
                        image.getInputStream(),
                        filePath,
                        StandardCopyOption.REPLACE_EXISTING
                );

                // 6. Save this path in database
                imageUrl = "/uploads/profile-images/" + fileName;
            }

        } catch (IOException e) {
            throw new RuntimeException("Could not save image", e);
        }
        if (image != null && !image.isEmpty()) {
            System.out.println("Image: " + image.getOriginalFilename());
        }
        user=userRepository.save( UserEntity.builder().username(signRequestDto.getUsername())
                .email(signRequestDto.getEmail()).date_of_birth(signRequestDto.getDateOfBirth())
                .password(passwordEncoder.encode(signRequestDto.getPassword())).
                roles(Set.of(Role.PATIENT)).imageUrl( imageUrl ).build());

        PatientEntity patientEntity = PatientEntity.builder().name(signRequestDto.getUsername())
                .email(signRequestDto.getEmail()).age(signRequestDto.getAge()).phone(signRequestDto.getPhone()).
                gender(signRequestDto.getGender()).

                user(user).build();
        patientRepository.save(patientEntity);
        return new SignResponseDto(user.getId(),user.getUsername());
    }

    private String uploadImage(MultipartFile image) {

        try {
            if (image == null || image.isEmpty()) {
                return null;
            }

            // Validate image type
            String contentType = image.getContentType();

            if (contentType == null ||
                    !contentType.startsWith("image/")) {
                throw new RuntimeException("Only image files are allowed");
            }

            // Generate unique filename
            String originalName = image.getOriginalFilename();
            String extension = "";

            if (originalName != null && originalName.contains(".")) {
                extension = originalName.substring(
                        originalName.lastIndexOf(".")
                ).toLowerCase();
            }

            String fileName = UUID.randomUUID() + extension;

            // Create uploads folder
            Path uploadPath = Paths.get("uploads");
            Files.createDirectories(uploadPath);

            // Save image
            Path filePath = uploadPath.resolve(fileName);

            Files.copy(image.getInputStream(), filePath);

            return fileName;

        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }
    }

}
