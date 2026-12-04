package com.ipn.mx.correo7cm2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI informacionApi() {
        return new OpenAPI().info(new Info()
                .title("API de envio de correos")
                .version("1.0.0")
                .description("Servicio REST que envia correos electronicos con un archivo adjunto "
                        + "a traves del servidor SMTP de Gmail.")
                .contact(new Contact().name("Josue Benjamin del Valle Hernandez")));
    }
}
