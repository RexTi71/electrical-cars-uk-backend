package com.dominik.backend.model.dto;

import java.time.OffsetDateTime;

public record ChargeWindowResponse(
        OffsetDateTime start,
        OffsetDateTime end,
        double cleanEnergyShare
) {
}
