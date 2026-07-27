package com.mayant.pokedex.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class NivelRequest {

    @NotNull(message = "El nuevo nivel es obligatorio")
    @Min(value = 1, message = "El nivel debe ser igual o mayor que 1")
    @Max(value = 100, message = "El nivel no puede ser mayor que 100")
    private Integer nivel;

    public NivelRequest() {
    }

    public Integer getNivel() {
        return nivel;
    }

    public void setNivel(Integer nivel) {
        this.nivel = nivel;
    }
}
