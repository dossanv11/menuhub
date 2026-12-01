package br.com.fiap.menuhub.configs;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI menuhub() {
        return new OpenAPI()
                .info(
                        new Info()
                                .title("MenuHub API")
                                .description("Project in development to a Java Development and Architecture Pos Tech @ FIAP")
                                .version("v.0.0.1")
                                .license(new License().name("Apache 2.0").url("https://github.com/dossanv11"))
                );
    }
}
