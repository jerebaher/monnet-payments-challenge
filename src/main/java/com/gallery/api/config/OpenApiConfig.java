package com.gallery.api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI digitalArtGalleryOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Digital Art Gallery API")
                        .description("RESTful API for managing digital artworks and artists")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Digital Art Gallery Team")
                                .email("contact@digitalartgallery.com")
                                .url("https://digitalartgallery.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}