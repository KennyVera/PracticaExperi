package com.example.practicaexpo.service;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import java.util.Map;
@Service
public class FacebookService {
    private final RestClient restClient;
    public FacebookService(RestClient.Builder builder) {
        // Base URL de la Graph API [cite: 79]
        this.restClient = builder.baseUrl("https://graph.facebook.com/v19.0").build();
    }
    public Map<String, Object> obtenerPerfil(String token) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/me")
                        .queryParam("fields", "id,name,email,picture")
                        .queryParam("access_token", token)
                        .build())
                .retrieve()
                // Mapeamos directamente el JSON de respuesta a un Map de Java
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }
}