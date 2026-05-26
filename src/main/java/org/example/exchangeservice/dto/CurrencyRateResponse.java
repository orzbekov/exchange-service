package org.example.exchangeservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class CurrencyRateResponse {

    private String name;

    private LocalDate date;

    private List<CurrencyResponse> currencies;

    @Data
    @Builder
    public static class CurrencyResponse {

        private String code;

        private Integer nominal;

        private BigDecimal rate;
    }
}
