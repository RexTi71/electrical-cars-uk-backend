package com.dominik.backend.energymix.nesoapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

@Configuration
public class NESORestClientConfig {


    @Bean
    public RestClient restClient(@Value("${api.url}") String baseApiUrl) {

        //Fix for RestClient replacing ':' character
        DefaultUriBuilderFactory uriFactory = new DefaultUriBuilderFactory(baseApiUrl);
        uriFactory.setEncodingMode(DefaultUriBuilderFactory.EncodingMode.NONE);

        return RestClient.builder()
                .uriBuilderFactory(uriFactory)
                .build();
    }
}
