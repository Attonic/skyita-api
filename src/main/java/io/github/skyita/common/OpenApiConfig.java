package io.github.skyita.common;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/** Metadados do Swagger UI (http://localhost:8080/swagger-ui.html). */
@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI skyitaOpenApi() {
        return new OpenAPI().info(new Info()
                .title("SkyIta API")
                .version("2.0.0")
                .description("API aberta para observação do céu de Itapecuru-Mirim (MA)."));
    }
}
