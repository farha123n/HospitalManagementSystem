package com.hospital.HospitalManagementSystem.error;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
public class ApiError {
    private LocalDateTime timeStamp;
    private String error;
    private HttpStatus statusCode;

    public ApiError(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public ApiError( String error,HttpStatus statusCode) {

        this.error = error;
        this.statusCode = statusCode;
    }
}
