package com.dominik.backend.model.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record CleanEnergyPeriod(
        OffsetDateTime from,
        OffsetDateTime to,
        Double cleanEnergyShare
) {
}
