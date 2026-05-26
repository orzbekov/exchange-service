package org.example.exchangeservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import tools.jackson.dataformat.xml.XmlMapper;


@Configuration
public class AppConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.builder().build();
    }

    @Bean
    public XmlMapper xmlMapper() {
        return XmlMapper.builder().build();
    }
}
