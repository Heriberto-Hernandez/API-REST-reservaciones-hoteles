package com.example.hotelreservas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Hotel Reservas API",
                version = "1.0.0",
                description = "API REST para la gestión integral de un sistema de reservas de hotel, incluyendo clientes, habitaciones y reservaciones.",
                contact = @Contact(
                        name = "Heriberto Hernandez",
                        email = "hernandezcheri18@gmail.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        servers = {
                @Server(
                        url = "http://localhost:8080",
                        description = "Servidor Local de Desarrollo"
                )
        }
)
public class OpenAPIConfig {
    }
