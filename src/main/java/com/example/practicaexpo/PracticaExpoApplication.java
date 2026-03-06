package com.example.practicaexpo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;

/**
 * Aplicación principal de PracticaExpo.
 *
 * Features habilitadas:
 * - REST API con CRUD
 * - OAuth2 (Google y Facebook)
 * - SOAP WebServices
 * - Caché distribuido
 * - OpenAPI/Swagger
 */
@SpringBootApplication
@EnableCaching
public class PracticaExpoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticaExpoApplication.class, args);
    }

}
