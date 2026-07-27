package com.mayant.pokedex.service;

import com.mayant.pokedex.dto.NivelRequest;
import com.mayant.pokedex.dto.PokemonRequest;
import com.mayant.pokedex.dto.PokemonResponse;
import com.mayant.pokedex.entity.Entrenador;
import com.mayant.pokedex.entity.Pokemon;
import com.mayant.pokedex.exception.ResourceNotFoundException;
import com.mayant.pokedex.repository.EntrenadorRepository;
import com.mayant.pokedex.repository.PokemonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public PokemonService(
            PokemonRepository pokemonRepository,
            EntrenadorRepository entrenadorRepository
    ) {
        this.pokemonRepository = pokemonRepository;
        this.entrenadorRepository = entrenadorRepository;
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> listarTodos() {
        return pokemonRepository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PokemonResponse buscarPorId(Long id) {
        Pokemon pokemon = obtenerPokemon(id);
        return convertirAResponse(pokemon);
    }

    @Transactional
    public PokemonResponse registrar(PokemonRequest request) {

        Entrenador entrenador = entrenadorRepository
                .findById(request.getEntrenadorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el entrenador con id "
                                + request.getEntrenadorId()
                ));

        Pokemon pokemon = new Pokemon();

        pokemon.setNombre(request.getNombre().trim());
        pokemon.setTipo(request.getTipo().trim());
        pokemon.setNivel(request.getNivel());
        pokemon.setFechaCaptura(request.getFechaCaptura());
        pokemon.setEntrenador(entrenador);

        Pokemon pokemonGuardado = pokemonRepository.save(pokemon);

        return convertirAResponse(pokemonGuardado);
    }

    @Transactional
    public PokemonResponse actualizarNivel(Long id, NivelRequest request) {

        Pokemon pokemon = obtenerPokemon(id);

        pokemon.setNivel(request.getNivel());

        Pokemon pokemonActualizado = pokemonRepository.save(pokemon);

        return convertirAResponse(pokemonActualizado);
    }

    @Transactional
    public void eliminar(Long id) {

        Pokemon pokemon = obtenerPokemon(id);

        pokemonRepository.delete(pokemon);
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> filtrarPorTipo(String tipo) {
        return pokemonRepository.findByTipoIgnoreCase(tipo)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> buscarPorNombre(String nombre) {
        return pokemonRepository
                .findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<PokemonResponse> ordenarPorNivel(String orden) {

        List<Pokemon> pokemones;

        if ("desc".equalsIgnoreCase(orden)) {
            pokemones = pokemonRepository.findAllByOrderByNivelDesc();
        } else {
            pokemones = pokemonRepository.findAllByOrderByNivelAsc();
        }

        return pokemones.stream()
                .map(this::convertirAResponse)
                .toList();
    }

    private Pokemon obtenerPokemon(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el Pokémon con id " + id
                ));
    }

    private PokemonResponse convertirAResponse(Pokemon pokemon) {
        return new PokemonResponse(
                pokemon.getId(),
                pokemon.getNombre(),
                pokemon.getTipo(),
                pokemon.getNivel(),
                pokemon.getFechaCaptura(),
                pokemon.getEntrenador().getId(),
                pokemon.getEntrenador().getNombre()
        );
    }
}