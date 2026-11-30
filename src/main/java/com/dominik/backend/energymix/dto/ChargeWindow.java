package com.dominik.backend.energymix.dto;

public record ChargeWindow(
        int from,
        int to,
        double cleanEnergyShare
) {
}
