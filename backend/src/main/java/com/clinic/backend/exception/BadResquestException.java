package com.clinic.backend.exception;

// Thrown when client input or business rule validation fails (HTTP 400)
public class BadResquestException extends RuntimeException{
    public BadResquestException(String message) {
        super(message);
    }
}
