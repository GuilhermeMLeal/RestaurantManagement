package br.com.restaurantManagement.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@OpenAPIDefinition
@Configuration
public class OpenApiConfig {
    // Will be initialized with spring
    @Bean
    public OpenAPI restaurantManagementSystemAPI() {
        return new OpenAPI()
                .info(new Info().title("Restaurant Management System API")
                        .description("First Tech Challenge of Post Graduation FIAP")
                        .version("v0.0.1").license(new License().name("Apache 2.0").url("")));
    }
}