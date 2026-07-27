package com.mayant.pokedex.repository;

import com.mayant.pokedex.entity.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PokemonRepository extends JpaRepository<Pokemon, Long> {

    List<Pokemon> findByTipoIgnoreCase(String tipo);

    List<Pokemon> findByNombreContainingIgnoreCase(String nombre);

    List<Pokemon> findAllByOrderByNivelAsc();

    List<Pokemon> findAllByOrderByNivelDesc();
}