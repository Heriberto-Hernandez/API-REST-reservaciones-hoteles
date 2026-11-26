package com.example.hotelreservas.IT;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@TestConfiguration
public class ApiHelper {
    @Bean
    public TestRestTemplate getRestTemplate(){
        return new TestRestTemplate(new RestTemplateBuilder()
                .basicAuthentication("spring","spring")
                );
    }
}
