package com.emplois_2af.emplois.application.configs;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API EMPLOIS 2AF")
                        .version("1.0")
                        .description("Documentation de l'API EMPLOIS 2AF"))
                .servers(List.of(
                        new Server().url("https://api.emplois.2af.ca/api").description("Serveur de production"),
                        new Server().url("http://localhost:8080/api").description("Serveur local")
                ));
    }
}
