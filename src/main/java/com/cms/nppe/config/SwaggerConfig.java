package com.cms.nppe.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Swagger/OpenAPI Configuration for Provider Registry REST API
 *
 * Provides OpenAPI documentation that can be accessed at:
 * - Swagger UI: /swagger-ui/index.html
 * - OpenAPI JSON: /v3/api-docs
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configure OpenAPI documentation
     *
     * @return OpenAPI instance with API metadata and configuration
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Provider Registry REST API")
                        .version("1.0.0")
                        .description("REST API for managing healthcare providers using DynamoDB and AWS")
                        .contact(new Contact()
                                .name("CMS Support")
                                .url("https://cms.gov")
                                .email("support@cms.gov"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server"),
                        new Server()
                                .url("https://api.example.com")
                                .description("Production Server")
                ));
    }
}

