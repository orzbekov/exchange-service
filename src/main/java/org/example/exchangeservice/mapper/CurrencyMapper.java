package org.example.exchangeservice.mapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.example.exchangeservice.dto.CurrencyRateResponse.CurrencyResponse;
import org.example.exchangeservice.dto.CurrencyRates.Currency;
import org.example.exchangeservice.entity.CurrencyEntity;
import org.springframework.stereotype.Component;


@Component
public class CurrencyMapper {

    public List<CurrencyResponse> mapToResponse(List<CurrencyEntity> entityList) {
        return entityList.stream()
            .map(entity -> CurrencyResponse.builder()
                .code(entity.getCode())
                .nominal(entity.getNominal())
                .rate(entity.getRate())
                .build())
            .toList();
    }

    public CurrencyEntity mapToEntity(String name, LocalDate date, Currency currency) {
        return CurrencyEntity.builder()
            .name(name)
            .date(date)
            .code(currency.getCode())
            .nominal(currency.getNominal())
            .rate(new BigDecimal(currency.getValue().replace(",", ".")))
            .build();
    }
}
