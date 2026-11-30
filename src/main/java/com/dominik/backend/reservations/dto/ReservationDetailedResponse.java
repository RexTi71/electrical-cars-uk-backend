package com.dominik.backend.reservations.dto;

import java.time.OffsetDateTime;

public record ReservationDetailedResponse(
        Long id,
        String chargerName,
        String chargerLocalization,
        OffsetDateTime start,
        OffsetDateTime end
) {
}
