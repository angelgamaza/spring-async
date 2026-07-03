package com.gamaza.examples.springasync.service.support;

import com.gamaza.examples.springasync.dto.response.sakura.CardDto;

import java.util.concurrent.CompletableFuture;

/**
 * Support Service for Sakura
 */
public interface SakuraSupportService {

    /**
     * Get the details of a single Card
     *
     * @param id The Card ID
     * @return The retrieved {@link CardDto} Details
     */
    CompletableFuture<CardDto> findCardById(String id);

}
