package com.dominik.backend.reservations.dto;

import com.dominik.backend.reservations.Reservation;

import java.time.OffsetDateTime;

public record ReservationResponse(
        Long id,
        String chargerName,
        OffsetDateTime start,
        OffsetDateTime end
) {
    public static ReservationResponse from(Reservation reservation){
        return new ReservationResponse(
                reservation.getId(),
                reservation.getCharger().getName(),
                reservation.getStart(),
                reservation.getEnd());
    }
}
