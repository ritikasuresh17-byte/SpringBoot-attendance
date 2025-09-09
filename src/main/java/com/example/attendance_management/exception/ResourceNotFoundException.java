package com.example.attendance_management.exception;

// Custom exception when something is not found
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

