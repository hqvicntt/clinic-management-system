package com.clinic.backend.exception;

// Thrown when an operation conflicts with the current state of the resource (HTTP 409)
public class ConflictException extends RuntimeException{
    public ConflictException(String message) {
        super(message);
    }
}
