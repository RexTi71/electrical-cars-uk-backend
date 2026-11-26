package com.dominik.backend.model.dto;

import java.time.LocalDate;
import java.util.List;

public record EnergyMixResponse(
        LocalDate day,
        List<FuelShare> generationMix,
        Double cleanEnergyShare
) {
}
