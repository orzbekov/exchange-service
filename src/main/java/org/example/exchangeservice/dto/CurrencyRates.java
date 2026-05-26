package org.example.exchangeservice.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonRootName;
import java.time.LocalDate;
import java.util.List;
import lombok.Data;
import tools.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty;


@Data
@JsonRootName(value = "CurrencyRates")
public class CurrencyRates {

    @JacksonXmlProperty(isAttribute = true, localName = "Name")
    private String name;

    @JsonFormat(pattern = "dd.MM.yyyy")
    @JacksonXmlProperty(isAttribute = true, localName = "Date")
    private LocalDate date;

    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "Currency")
    private List<Currency> currencyList;

    @Data
    public static class Currency {

        @JacksonXmlProperty(isAttribute = true, localName = "ISOCode")
        private String code;

        @JacksonXmlProperty(localName = "Nominal")
        private Integer nominal;

        @JacksonXmlProperty(localName = "Value")
        private String value;
    }
}
