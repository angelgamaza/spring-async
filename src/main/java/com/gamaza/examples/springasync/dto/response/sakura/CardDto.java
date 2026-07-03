package com.gamaza.examples.springasync.dto.response.sakura;

import com.fasterxml.jackson.annotation.JsonAlias;

import java.io.Serializable;

/**
 * Sakura Card Data
 */
public record CardDto(
        @JsonAlias("_id") String id,
        @JsonAlias("name") String name,
        @JsonAlias("urlImage") String imageUrl
) implements Serializable {
}
