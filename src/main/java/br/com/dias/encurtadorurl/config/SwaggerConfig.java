package br.com.dias.encurtadorurl.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Encurtador de URL")
                        .version("v1.0")
                        .description("Documentação da API de encurtamento de URLs")
                        .contact(new Contact()
                                .name("Matheus Dias")
                                .email("matheuspdias@outlook.com.br")));
    }
}
