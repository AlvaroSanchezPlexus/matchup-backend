package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ratings")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idRating;

    // Relación: El rating pertenece a UNA quedada
    @ManyToOne
    @JoinColumn(name = "id_quedada", nullable = false)
    private Quedada quedada;

    // Relación: El usuario que PUNTÚA
    @ManyToOne
    @JoinColumn(name = "id_valorador", nullable = false)
    private Usuario valorador;

    // Relación: El usuario que RECIBE la puntuación
    @ManyToOne
    @JoinColumn(name = "id_valorado", nullable = false)
    private Usuario valorado;

    @Column(nullable = false)
    private Integer nivelNota; // ej. del 1 al 5

    @Column(nullable = false)
    private Integer deportividadNota; // ej. del 1 al 5
}