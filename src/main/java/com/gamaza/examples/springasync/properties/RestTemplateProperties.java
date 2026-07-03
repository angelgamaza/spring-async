package com.gamaza.examples.springasync.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * RestTemplate Properties
 */
@ConfigurationProperties(prefix = "application.resttemplate")
public record RestTemplateProperties(Long connectTimeout, Long readTimeout) {
}
