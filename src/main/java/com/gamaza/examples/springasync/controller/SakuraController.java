package com.gamaza.examples.springasync.controller;

import com.gamaza.examples.springasync.dto.response.sakura.CardDto;
import com.gamaza.examples.springasync.service.SakuraService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/cards")
public class SakuraController {

    // Injection variables
    private final SakuraService service;

    public SakuraController(SakuraService service) {
        this.service = service;
    }

    @PostMapping
    public List<CardDto> findCardsByIds(@RequestBody List<String> ids) {
        return service.findCardsByIds(ids);
    }

}
