package com.dominik.backend.energymix.dto;

import java.time.OffsetDateTime;

public record ChargeWindowResponse(
        OffsetDateTime start,
        OffsetDateTime end,
        double cleanEnergyShare
) {
}
