package com.gamaza.examples.springasync.service;

import com.gamaza.examples.springasync.dto.response.sakura.CardDto;

import java.util.List;

/**
 * Sakura Service
 */
public interface SakuraService {

    /**
     * Get Sakura Cards by IDs
     *
     * @param ids Card Ids
     * @return {@link List} of {@link CardDto}
     */
    List<CardDto> findCardsByIds(List<String> ids);

}
