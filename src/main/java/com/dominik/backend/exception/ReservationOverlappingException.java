package com.dominik.backend.exception;

public class ReservationOverlappingException extends RuntimeException {
    public ReservationOverlappingException(String message) {
        super(message);
    }
}
