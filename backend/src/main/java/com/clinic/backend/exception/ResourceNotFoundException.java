package com.clinic.backend.exception;

// Thrown when a requested entity or record does not exist in the database (HTTP 404)
public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
