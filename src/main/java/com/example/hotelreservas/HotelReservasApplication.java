package com.example.hotelreservas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class HotelReservasApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelReservasApplication.class, args);
    }

}
