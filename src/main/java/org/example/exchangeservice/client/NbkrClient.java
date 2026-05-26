package org.example.exchangeservice.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;


@Slf4j
@Service
@RequiredArgsConstructor
public class NbkrClient {

    private final RestClient restClient;

    public String getDailyCurrency() {
        log.info("Отправка HTTP-запроса к НБКР для получения ежедневных курсов валют...");
        try {
            String xml = restClient.get()
                .uri("https://www.nbkr.kg/XML/daily.xml")
                .accept(MediaType.APPLICATION_XML)
                .retrieve()
                .body(String.class);

            return xml;
        } catch (RestClientException ex) {
            log.error("Ошибка при обращении к API НБКР: {}", ex.getMessage());
            throw ex;
        }
    }
}
