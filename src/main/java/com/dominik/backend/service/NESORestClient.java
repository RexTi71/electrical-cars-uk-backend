package com.dominik.backend.service;

import com.dominik.backend.model.dto.GenerationResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriBuilder;

import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
public class NESORestClient {
    private final RestClient restClient;
    private static final DateTimeFormatter API_DATE_FORMAT = DateTimeFormatter
            .ofPattern("yyyy-MM-dd'T'HH:mm'Z'")
            .withZone(ZoneOffset.UTC);

    @Value("${timezone}")
    private ZoneId ukZone;

    public NESORestClient(RestClient restClient){
        this.restClient = restClient;
    }
    public GenerationResponse getGenerationMix(LocalDate start, LocalDate end){

        // NESO API requires the start timestamp to be offset by 30 minutes.
        // Without this offset, the API may include the final 30-minute
        // interval from the previous day in the response.
        String from = API_DATE_FORMAT.format(
                start.atStartOfDay(ukZone)
                        .plusMinutes(30)
                        .toInstant()
        );
        String to = API_DATE_FORMAT.format(
                end.atStartOfDay(ukZone).toInstant()
        );
        return restClient.get()
                .uri("/{from}/{to}", from, to)
                .retrieve()
                .body(GenerationResponse.class);
    }
    public GenerationResponse getGenerationMixTo(LocalDate date){

        String from = API_DATE_FORMAT.format(
                LocalDate.now(ukZone).atStartOfDay(ukZone).toInstant()
        );
        String to = API_DATE_FORMAT.format(
                date.plusDays(1).atStartOfDay(ukZone).toInstant()
        );

        return restClient.get()
                .uri("/{from}/{to}", from, to)
                .retrieve()
                .body(GenerationResponse.class);
    }


}
