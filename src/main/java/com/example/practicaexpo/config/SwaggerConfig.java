package com.example.practicaexpo.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de OpenAPI/Swagger.
 * Acceso: http://localhost:8080/swagger-ui.html
 */
@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "PracticaExpo API",
        version = "1.0.0",
        description = "API REST con Spring Boot, PostgreSQL, OAuth2 y SOAP WebServices",
        contact = @Contact(
            name = "Soporte",
            url = "https://www.practicaexpo.com",
            email = "soporte@practicaexpo.com"
        ),
        license = @License(
            name = "Apache 2.0",
            url = "https://www.apache.org/licenses/LICENSE-2.0.html"
        )
    ),
    servers = {
        @Server(
            url = "http://localhost:8080",
            description = "Servidor local"
        ),
        @Server(
            url = "https://api.practicaexpo.com",
            description = "Servidor de producción"
        )
    }
)
@SecurityScheme(
    name = "OAuth2",
    type = SecuritySchemeType.OAUTH2,
    in = SecuritySchemeIn.HEADER,
    description = "OAuth2 con Google y Facebook",
    flows = @io.swagger.v3.oas.annotations.security.OAuthFlows(
        authorizationCode = @io.swagger.v3.oas.annotations.security.OAuthFlow(
            authorizationUrl = "https://accounts.google.com/o/oauth2/v2/auth",
            tokenUrl = "https://oauth2.googleapis.com/token",
            scopes = {
                @io.swagger.v3.oas.annotations.security.OAuthScope(
                    name = "openid",
                    description = "OpenID"
                ),
                @io.swagger.v3.oas.annotations.security.OAuthScope(
                    name = "profile",
                    description = "Perfil de usuario"
                ),
                @io.swagger.v3.oas.annotations.security.OAuthScope(
                    name = "email",
                    description = "Email"
                )
            }
        )
    )
)
public class SwaggerConfig {
    // La configuración se declara con las anotaciones de OpenAPI
}

