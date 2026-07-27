package com.mayant.pokedex.controller;

import com.mayant.pokedex.entity.Entrenador;
import com.mayant.pokedex.service.EntrenadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entrenadores")
@CrossOrigin(origins = "http://localhost:4200")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    public EntrenadorController(
            EntrenadorService entrenadorService
    ) {
        this.entrenadorService = entrenadorService;
    }

    @GetMapping
    public ResponseEntity<List<Entrenador>> listarTodos() {
        return ResponseEntity.ok(
                entrenadorService.listarTodos()
        );
    }
}
