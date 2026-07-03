package com.gamaza.examples.springasync.service.support.impl;

import com.gamaza.examples.springasync.dto.response.sakura.CardDto;
import com.gamaza.examples.springasync.exception.GenericRuntimeException;
import com.gamaza.examples.springasync.exception.NotFoundException;
import com.gamaza.examples.springasync.service.support.SakuraSupportService;
import com.gamaza.examples.springasync.util.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.CompletableFuture;

import static org.springframework.http.HttpStatus.OK;

@Service
public class SakuraSupportServiceImpl implements SakuraSupportService {

    // Logger
    private final Logger logger = LoggerFactory.getLogger(this.getClass().getSimpleName());

    @Value("${application.sakura.api}")
    private String sakuraApiBaseUrl;

    // Injection variables
    private final RestTemplate restTemplate;

    public SakuraSupportServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Async
    @Override
    public CompletableFuture<CardDto> findCardById(String id) {
        try {
            // Build the Sakura API URL
            String url = String.format("%s/cards/%s", sakuraApiBaseUrl, id);
            // Perform the REST API Call
            ResponseEntity<CardDto> response = restTemplate.getForEntity(url, CardDto.class);
            // Get body if not null
            if (response.getStatusCode() == OK && response.getBody() != null) {
                return CompletableFuture.supplyAsync(response::getBody);
            } else {
                throw new GenericRuntimeException(
                        String.format("Failed to fetch Card with ID [%s], status code: %s", id, response.getStatusCode())
                );
            }
        } catch (HttpClientErrorException.NotFound e) {
            String errorDescription = ExceptionUtils.getCauseOrDefaultMessage(e);
            logger.error("Unable to retrieve the Card with ID [{}], cause was: {}", id, errorDescription);
            return CompletableFuture.failedFuture(new NotFoundException("Card", String.format("id=%s", id)));
        } catch (Exception e) {
            logger.error(ExceptionUtils.getCauseOrDefaultMessage(e));
            return CompletableFuture.failedFuture(e);
        }
    }

}
