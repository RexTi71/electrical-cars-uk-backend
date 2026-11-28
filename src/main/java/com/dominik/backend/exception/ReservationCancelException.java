package com.dominik.backend.exception;

public class ReservationCancelException extends RuntimeException {
    public ReservationCancelException(String message) {
        super(message);
    }
}
