package org.example.exchangeservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyScheduler {

    private final CurrencyService currencyService;

    @Scheduled(cron = "0 0 9 * * *", zone = "Asia/Bishkek")
    public void scheduledGetDailyCurrencyRate() {
        log.info("Запуск планировщика получения курсов валют НБКР...");
        try {
            currencyService.getDailyCurrencyRate();
            log.info("Планировщик успешно завершил работу.");
        } catch (Exception e) {
            log.error("Ошибка в работе планировщика: {}", e.getMessage(), e);
        }
    }
}
