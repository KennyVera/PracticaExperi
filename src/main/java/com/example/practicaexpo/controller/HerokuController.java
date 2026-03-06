package com.example.practicaexpo.controller;

import com.example.practicaexpo.service.HerokuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/heroku")
@RequiredArgsConstructor
public class HerokuController {

    private final HerokuService herokuService;

    @GetMapping("/apps")
    public ResponseEntity<List<Map<String, Object>>> apps() {
        return ResponseEntity.ok(herokuService.listarApps());
    }

    @GetMapping("/apps/{nombre}")
    public ResponseEntity<Map<String, Object>> infoApp(@PathVariable String nombre) {
        return ResponseEntity.ok(herokuService.infoApp(nombre));
    }
}