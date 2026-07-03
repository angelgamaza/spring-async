package com.gamaza.examples.springasync.service.impl;

import com.gamaza.examples.springasync.dto.response.sakura.CardDto;
import com.gamaza.examples.springasync.service.SakuraService;
import com.gamaza.examples.springasync.service.support.SakuraSupportService;
import com.gamaza.examples.springasync.util.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

import static java.util.concurrent.TimeUnit.SECONDS;

@Service
public class SakuraServiceImpl implements SakuraService {

    // Logger
    private final Logger logger = LoggerFactory.getLogger(this.getClass().getSimpleName());

    // Injection variables
    private final SakuraSupportService supportService;

    public SakuraServiceImpl(SakuraSupportService supportService) {
        this.supportService = supportService;
    }

    @Override
    public List<CardDto> findCardsByIds(List<String> ids) {
        // 1. Create a list with Asynchronous executions
        List<CompletableFuture<CardDto>> futures = ids
                .stream()
                .map(current -> supportService.findCardById(current)
                        .orTimeout(5, SECONDS)
                        .exceptionally(ex -> {
                            logger.error("Error retrieving Card with ID [{}], cause was: {}", current, ExceptionUtils.getCauseOrDefaultMessage(ex));
                            return null;
                        })
                )
                .toList();

        // 2. Execute Product Details retrieval
        return CompletableFuture
                .allOf(futures.toArray(CompletableFuture[]::new))
                .thenApply(current ->
                        futures.stream()
                                .map(CompletableFuture::join)
                                .filter(Objects::nonNull)
                                .toList()
                )
                .join();
    }

}
