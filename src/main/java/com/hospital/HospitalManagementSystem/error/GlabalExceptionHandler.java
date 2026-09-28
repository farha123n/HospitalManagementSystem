package com.hospital.HospitalManagementSystem.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlabalExceptionHandler {
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiError> handleUserNameNotFoundExeption(UsernameNotFoundException exp){
       ApiError apiError=new ApiError("userName not found with userName"+exp.getMessage(), HttpStatus.NOT_FOUND);
       return new ResponseEntity<>(apiError,apiError.getStatusCode());
    }
}
