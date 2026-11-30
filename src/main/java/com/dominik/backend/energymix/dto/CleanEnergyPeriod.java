package com.dominik.backend.energymix.dto;

import java.time.OffsetDateTime;

public record CleanEnergyPeriod(
        OffsetDateTime from,
        OffsetDateTime to,
        Double cleanEnergyShare
) {
}
