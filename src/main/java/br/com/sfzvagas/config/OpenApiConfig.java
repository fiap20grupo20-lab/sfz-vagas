package br.com.sfzvagas.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI sfzVagasOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SFZ Vagas API")
                        .description("API do Sus Fila Zero")
                        .version("v1"));
    }
}
