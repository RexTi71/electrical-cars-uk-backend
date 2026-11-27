package com.dominik.backend.model.dto;

public record ChargeWindow(
        int from,
        int to,
        double cleanEnergyShare
) {
}
