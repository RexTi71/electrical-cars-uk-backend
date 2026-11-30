package com.dominik.backend.energymix.nesoapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GenerationResponse(
        List<GenerationPeriod> data
) {
}

