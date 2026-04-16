package com.examen.nova.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ConfigClient {

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}
