package com.example.library.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI libraryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Campus Library Flow API")
                        .version("v1")
                        .description("API monolithique pour la gestion des livres et des prets")
                        .contact(new Contact()
                                .name("Campus Library Team")));
    }
}
