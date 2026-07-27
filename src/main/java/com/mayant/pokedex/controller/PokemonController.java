package com.mayant.pokedex.controller;

import com.mayant.pokedex.dto.NivelRequest;
import com.mayant.pokedex.dto.PokemonRequest;
import com.mayant.pokedex.dto.PokemonResponse;
import com.mayant.pokedex.service.PokemonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pokemones")
@CrossOrigin(origins = "http://localhost:4200")
public class PokemonController {

    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping
    public ResponseEntity<List<PokemonResponse>> listarTodos() {
        return ResponseEntity.ok(pokemonService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PokemonResponse> buscarPorId(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(pokemonService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<PokemonResponse> registrar(
            @Valid @RequestBody PokemonRequest request
    ) {
        PokemonResponse pokemonRegistrado =
                pokemonService.registrar(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pokemonRegistrado);
    }

    @PatchMapping("/{id}/nivel")
    public ResponseEntity<PokemonResponse> actualizarNivel(
            @PathVariable Long id,
            @Valid @RequestBody NivelRequest request
    ) {
        return ResponseEntity.ok(
                pokemonService.actualizarNivel(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id
    ) {
        pokemonService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<PokemonResponse>> filtrarPorTipo(
            @RequestParam String tipo
    ) {
        return ResponseEntity.ok(
                pokemonService.filtrarPorTipo(tipo)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<PokemonResponse>> buscarPorNombre(
            @RequestParam String nombre
    ) {
        return ResponseEntity.ok(
                pokemonService.buscarPorNombre(nombre)
        );
    }

    @GetMapping("/ordenar")
    public ResponseEntity<List<PokemonResponse>> ordenarPorNivel(
            @RequestParam(defaultValue = "asc") String orden
    ) {
        return ResponseEntity.ok(
                pokemonService.ordenarPorNivel(orden)
        );
    }
}