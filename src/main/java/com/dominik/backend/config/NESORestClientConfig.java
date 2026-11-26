package com.dominik.backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class NESORestClientConfig {

    @Value("${api.url}")
    private String baseApiUrl;

    @Bean
    public RestClient restClient(){
        return RestClient.create(baseApiUrl);
    }
}
