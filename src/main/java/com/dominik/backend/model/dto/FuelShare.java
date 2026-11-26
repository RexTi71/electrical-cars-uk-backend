package com.dominik.backend.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FuelShare(
        String fuel,
        double perc
) {
}
