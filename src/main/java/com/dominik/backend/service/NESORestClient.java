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

    @Value("${timezone}")
    private ZoneId ukZone;

    public NESORestClient(RestClient restClient){
        this.restClient = restClient;
    }

    public GenerationResponse getGenerationMixTo(LocalDate date){
        final DateTimeFormatter API_DATE_FORMAT =
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm'Z'")
                        .withZone(ZoneOffset.UTC);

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
