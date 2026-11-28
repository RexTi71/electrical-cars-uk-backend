package com.dominik.backend.model.dto;

import java.time.OffsetDateTime;

public record ReservationResponse(
        String chargerName,
        OffsetDateTime start,
        OffsetDateTime end
) {
}
