package com.example.practicaexpo.controller;

import com.example.practicaexpo.service.FacebookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/facebook")
@RequiredArgsConstructor
public class FacebookController {

    private final FacebookService facebookService;
    @GetMapping("/perfil")
    public ResponseEntity<Map<String, Object>> perfil(
            @RegisteredOAuth2AuthorizedClient("facebook")
            OAuth2AuthorizedClient authorizedClient) {

        String token = authorizedClient
                .getAccessToken()
                .getTokenValue();

        Map<String, Object> datos = facebookService.obtenerPerfil(token);
        return ResponseEntity.ok(datos);
    }
}