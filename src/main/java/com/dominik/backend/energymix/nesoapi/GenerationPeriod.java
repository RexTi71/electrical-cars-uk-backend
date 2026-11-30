package com.dominik.backend.energymix.nesoapi;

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
