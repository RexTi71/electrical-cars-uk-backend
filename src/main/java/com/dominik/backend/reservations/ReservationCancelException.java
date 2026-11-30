package com.dominik.backend.reservations;

/**
 * Thrown when cancelling a reservation is not possible.
 */
public class ReservationCancelException extends RuntimeException {
    public ReservationCancelException(String message) {
        super(message);
    }
}
