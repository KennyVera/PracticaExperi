package com.example.practicaexpo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class PerfilController {

    /**
     * GET /api/usuarios/perfil
     * Devuelve el nombre, email y foto del usuario autenticado por OAuth2.
     */
    @GetMapping("/perfil")
    public ResponseEntity<Map<String, String>> perfil(
            @AuthenticationPrincipal OAuth2User principal) {

        // Validación de seguridad básica: si no hay sesión activa, devolvemos un error 401
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Map<String, String> datos = new HashMap<>();
        datos.put("nombre", principal.getAttribute("name"));
        datos.put("email", principal.getAttribute("email"));

        // Nota: "picture" es el atributo estándar que devuelve Google.
        // Si más adelante integras Facebook, puede que el nombre del atributo cambie un poco.
        datos.put("foto",  principal.getAttribute("picture"));

        return ResponseEntity.ok(datos);
    }
}