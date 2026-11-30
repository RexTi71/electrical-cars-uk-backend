package com.dominik.backend.reservations.dto;

import com.dominik.backend.reservations.Reservation;
import jakarta.validation.constraints.*;

import java.time.Duration;
import java.time.OffsetDateTime;

public record ReservationRequest(
        @NotNull(message = "Charger id is required.")
        Long chargerId,

        @NotNull(message = "Start date is required.")
        @FutureOrPresent(message = "Date must be future or present.")
        OffsetDateTime start,

        @NotNull(message = "End date is required.")
        @FutureOrPresent(message = "Date must be future or present.")
        OffsetDateTime end,

        @NotBlank(message = "Email is required.")
        @Email(message = "Provided email was not valid.")
        String email
) {
    public static Reservation from(ReservationRequest request) {
        return new Reservation(null,
                null,
                request.start(),
                request.end(),
                request.email());
    }

    @AssertTrue(message = "Reservation must last between 1 and 6 hours.")
    public boolean isDurationValid() {
        if (start == null || end == null) return true;
        Duration d = Duration.between(start, end);
        return d.compareTo(Duration.ofHours(1)) >= 0
                && d.compareTo(Duration.ofHours(6)) <= 0;
    }
}