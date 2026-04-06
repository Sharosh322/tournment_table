package com.tournament.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tournamentOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Tournament Table API")
                        .description("REST API для регистрации результатов матчей и получения турнирной таблицы")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Developer")
                                .email("developer@example.com"))
                        .license(new License()
                                .name("Apache 2.0")));
    }
}