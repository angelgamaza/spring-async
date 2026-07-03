package com.gamaza.examples.springasync.config.rest;

import com.gamaza.examples.springasync.properties.RestTemplateProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * RestTemplate configuration
 */
@Configuration
public class RestTemplateConfig {

    // Injection variables
    private final RestTemplateProperties properties;

    public RestTemplateConfig(RestTemplateProperties properties) {
        this.properties = properties;
    }

    @Bean
    RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder) {
        return restTemplateBuilder
                .connectTimeout(Duration.ofMillis(properties.connectTimeout()))
                .readTimeout(Duration.ofMillis(properties.readTimeout()))
                .build();
    }

}
