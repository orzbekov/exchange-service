package org.example.exchangeservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.exchangeservice.dto.CurrencyRateResponse;
import org.example.exchangeservice.service.CurrencyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/currency")
@RequiredArgsConstructor
public class CurrencyController {

    private final CurrencyService currencyService;

    @GetMapping
    public ResponseEntity<CurrencyRateResponse> getDailyCurrency() {
        return ResponseEntity.ok(currencyService.getDailyCurrencyRate());
    }
}
