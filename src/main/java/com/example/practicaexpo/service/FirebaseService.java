package com.example.practicaexpo.service;

import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class FirebaseService {

    @Value("${firebase.database.url}")
    private String firebaseUrl;

    @Value("${firebase.api.key}")
    private String apiKey;

    private final RestClient restClient;

    public FirebaseService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    /**
     * Escribir un registro de log en Firebase.
     * Firebase genera automáticamente un ID único (push_id) con POST.
     * @param log Mapa con los datos a persistir.
     */
    public Map<String, Object> guardarLog(Map<String, Object> log) {
        return restClient.post()
                .uri(firebaseUrl + "/logs.json?auth=" + apiKey)
                .body(log)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }

    /**
     * Leer todos los logs almacenados en Firebase.
     */
    public Map<String, Object> obtenerLogs() {
        Logger log = null;
        log.debug("Obteniendo logs de Firebase");
        return restClient.get()
                .uri(firebaseUrl + "/logs.json?auth=" + apiKey)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
    }

    /**
     * Eliminar un log específico por su ID.
     */
    public void eliminarLog(String pushId) {
        Logger log = null;
        log.debug("Eliminando log en Firebase: {}", pushId);
        restClient.delete()
                .uri(firebaseUrl + "/logs/" + pushId + ".json?auth=" + apiKey)
                .retrieve()
                .toBodilessEntity();
    }
}

