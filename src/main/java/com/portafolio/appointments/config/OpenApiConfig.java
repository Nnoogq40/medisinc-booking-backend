package com.portafolio.appointments.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MediSinc API — Booking System")
                        .version("1.0.0")
                        .description("API REST para la gestión y reserva concurrente de citas médicas.")
                        .contact(new Contact()
                                .name("Soporte MediSinc")
                                .email("contacto@medisinc.com")));
    }
}