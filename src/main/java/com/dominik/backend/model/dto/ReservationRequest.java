package com.dominik.backend.model.dto;

import com.dominik.backend.model.entity.Reservation;

import java.time.OffsetDateTime;

public record ReservationRequest(
        Long chargerId,
        OffsetDateTime start,
        OffsetDateTime end,
        String email
) {
    public static Reservation from(ReservationRequest request){
        return new Reservation(null,
                null,
                request.start(),
                request.end(),
                request.email());
    }
}
