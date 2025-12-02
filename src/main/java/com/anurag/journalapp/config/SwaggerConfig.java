package com.anurag.journalapp.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("📝 Journal Application — Secure Personal Journaling")
                        .description("""
                                A secure and robust backend for a personal journaling application, enabling users to create, manage, and reflect on their daily entries with confidence.
                                This platform features JWT-based authentication for security, cloud storage with MongoDB Atlas, and performance optimization through Redis caching.

                                ### 🔗 Links
                                ---
                                - [Backend Repository](https://github.com/anurag-tarai/JournalApplication)

                                ### 👤 Contact
                                ---
                                **Author:** Anurag Tarai | 📧 [anurag.tarai01@gmail.com](mailto:anurag.tarai01@gmail.com) | 🔗 [LinkedIn](https://linkedin.com/in/anurag-tarai)
                                """)
                        .version("1.0.0"))
                .addSecurityItem(new SecurityRequirement().addList("BearerAuth"))
                .components(new Components().addSecuritySchemes("BearerAuth",
                        new SecurityScheme()
                                .name("Authorization")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
