package com.gamaza.examples.springasync.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Asynchronous Executor Properties
 */
@ConfigurationProperties(prefix = "application.async-executor")
public record AsyncExecutorProperties(Integer coreSize, Integer maxSize, Integer queueCapacity, String threadNamePrefix) {
}