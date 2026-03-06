package com.example.practicaexpo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * Servicio que consulta la Heroku Platform API.
 * Documentación: https://devcenter.heroku.com/articles/platform-api-reference
 *
 * Autenticación: Token Bearer en cabecera Authorization.
 * Cabecera Accept obligatoria: application/vnd.heroku+json; version=3
 */
@Service
public class HerokuService {

    @Value("${heroku.api.key}")
    private String herokuApiKey;

    private final RestClient restClient;

    public HerokuService(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://api.heroku.com")
                // Se configura la cabecera por defecto que exige Heroku
                .defaultHeader(HttpHeaders.ACCEPT, "application/vnd.heroku+json; version=3")
                .build();
    }

    /**
     * Listar todas las aplicaciones desplegadas en la cuenta.
     */
    public List<Map<String, Object>> listarApps() {
        return restClient.get()
                .uri("/apps")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + herokuApiKey)
                .retrieve()
                // Convertimos directamente el array JSON a una Lista de Mapas de Java
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {});
    }

    /**
     * Obtener información de despliegue de una app específica.
     * @param appName Nombre de la app en Heroku.
     */
    public Map<String, Object> infoApp(String appName) {
        return restClient.get()
                .uri("/apps/" + appName)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + herokuApiKey)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }
}
