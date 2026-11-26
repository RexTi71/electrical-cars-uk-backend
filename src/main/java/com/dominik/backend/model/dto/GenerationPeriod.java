package com.dominik.backend.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GenerationPeriod(
        OffsetDateTime from,
        OffsetDateTime to,
        @JsonProperty("generationmix") List<FuelShare> generationMix
        ){
    
}
