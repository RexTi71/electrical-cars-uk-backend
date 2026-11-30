package com.dominik.backend.energymix.nesoapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FuelShare(
        String fuel,
        double perc
) {
}
