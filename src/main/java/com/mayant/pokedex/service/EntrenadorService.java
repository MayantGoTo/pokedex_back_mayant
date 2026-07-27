package com.mayant.pokedex.service;

import com.mayant.pokedex.entity.Entrenador;
import com.mayant.pokedex.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(
            EntrenadorRepository entrenadorRepository
    ) {
        this.entrenadorRepository = entrenadorRepository;
    }

    @Transactional(readOnly = true)
    public List<Entrenador> listarTodos() {
        return entrenadorRepository.findAll();
    }
}