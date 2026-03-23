package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "deportes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Deporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDeporte;

    @Column(nullable = false, unique = true)
    private String nombre;

    @Column(name = "jugadores_default")
    private Integer jugadoresDefault;
}