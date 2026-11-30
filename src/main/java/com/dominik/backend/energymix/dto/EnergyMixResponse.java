package com.dominik.backend.energymix.dto;

import com.dominik.backend.energymix.nesoapi.FuelShare;

import java.time.LocalDate;
import java.util.List;

public record EnergyMixResponse(
        LocalDate day,
        List<FuelShare> generationMix,
        Double cleanEnergyShare
) {
}
