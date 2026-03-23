package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUsuario;

    @Column(nullable = false)
    private String nombre;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private Double ubicacionLatitud;
    private Double ubicacionLongitud;
    
    @Column(columnDefinition = "numeric default 100.0")
    private Double fiabilidadScore = 100.0;

    @Column(updatable = false)
    private LocalDateTime fechaRegistro = LocalDateTime.now();

    // Relación: Un usuario puede organizar MUCHAS quedadas (1:M)
    @OneToMany(mappedBy = "organizador")
    private List<Quedada> quedadasOrganizadas;
}