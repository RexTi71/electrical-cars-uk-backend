package com.dominik.backend.model.dto;

import java.time.LocalDate;

public record ChargeWindowResponse(
        LocalDate start,
        int hourStart,
        LocalDate end,
        int hourEnd,
        double cleanEnergyShare
) {
}
