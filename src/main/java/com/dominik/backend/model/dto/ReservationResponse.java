package com.dominik.backend.model.dto;

import com.dominik.backend.model.entity.Reservation;

import java.time.OffsetDateTime;

public record ReservationResponse(
        String chargerName,
        OffsetDateTime start,
        OffsetDateTime end
) {
    public static ReservationResponse from(Reservation reservation){
        return new ReservationResponse(
                reservation.getCharger().getName(),
                reservation.getStart(),
                reservation.getEnd());
    }
}
