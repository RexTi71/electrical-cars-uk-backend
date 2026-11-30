package com.dominik.backend.reservations;

/**
 * Thrown when trying to add reservation, when other reservation is overlapping.
 */
public class ReservationOverlappingException extends RuntimeException {
    public ReservationOverlappingException(String message) {
        super(message);
    }
}
