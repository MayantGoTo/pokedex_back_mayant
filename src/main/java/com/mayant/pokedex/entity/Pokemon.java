package com.mayant.pokedex.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "pokemones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del Pokémon es obligatorio")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El tipo del Pokémon es obligatorio")
    @Column(nullable = false, length = 50)
    private String tipo;

    @NotNull(message = "El nivel del Pokémon es obligatorio")
    @Min(value = 1, message = "El nivel debe ser igual o mayor que 1")
    @Max(value = 100, message = "El nivel no puede ser mayor que 100")
    @Column(nullable = false)
    private Integer nivel;

    @PastOrPresent(
            message = "La fecha de captura no puede ser una fecha futura"
    )
    @Column(name = "fecha_captura")
    private LocalDate fechaCaptura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id", nullable = false)
    @JsonIgnoreProperties({"pokemones", "hibernateLazyInitializer", "handler"})
    private Entrenador entrenador;
}