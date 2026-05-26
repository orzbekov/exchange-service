package org.example.exchangeservice.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exchangeservice.client.NbkrClient;
import org.example.exchangeservice.dto.CurrencyRateResponse;
import org.example.exchangeservice.dto.CurrencyRates;
import org.example.exchangeservice.entity.CurrencyEntity;
import org.example.exchangeservice.mapper.CurrencyMapper;
import org.example.exchangeservice.repository.CurrencyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.dataformat.xml.XmlMapper;


@Slf4j
@Service
@RequiredArgsConstructor
public class CurrencyService {

    private final NbkrClient nbkrClient;

    private final CurrencyRepository repository;

    private final XmlMapper xmlMapper;
    private final CurrencyMapper currencyMapper;

    @Transactional
    public CurrencyRateResponse getDailyCurrencyRate() {
        log.info("Запрос ежедневных курсов валют от НБКР...");
        String xml = nbkrClient.getDailyCurrency();
        CurrencyRates currencyRates = parseResponse(xml);

        String name = currencyRates.getName();
        LocalDate date = currencyRates.getDate();

        List<CurrencyEntity> entityList = currencyRates.getCurrencyList().stream()
            .map(currency -> currencyMapper.mapToEntity(name, date, currency))
            .toList();

        List<CurrencyEntity> savedCurrencies = upsertCurrencies(entityList);

        return CurrencyRateResponse.builder()
            .name(name)
            .date(date)
            .currencies(currencyMapper.mapToResponse(savedCurrencies))
            .build();
    }

    private List<CurrencyEntity> upsertCurrencies(List<CurrencyEntity> entities) {
        List<CurrencyEntity> savedEntities = new ArrayList<>();
        for (CurrencyEntity entity : entities) {
            savedEntities.add(
                repository.upsert(
                    entity.getCode(),
                    entity.getName(),
                    entity.getNominal(),
                    entity.getRate(),
                    entity.getDate()
                )
            );
        }
        return savedEntities;
    }

    private CurrencyRates parseResponse(String xml) {
        try {
            return xmlMapper.readValue(xml, CurrencyRates.class);
        } catch (Exception e) {
            log.error("Ошибка десериализации XML. Текст ошибки: {}", e.getMessage());
            throw e;
        }
    }
}
