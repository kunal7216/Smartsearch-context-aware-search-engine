package com.kunal.smartsearch.config;
import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;
@Configuration public class OpenApiConfig { @Bean public OpenAPI api(){ return new OpenAPI().info(new Info().title("SmartSearch Context-Aware Search Engine API").description("Search backend with indexing, ranking, query expansion, cache, autocomplete and analytics.").version("1.0.0")); } }
