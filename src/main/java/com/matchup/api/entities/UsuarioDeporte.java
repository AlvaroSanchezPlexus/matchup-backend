package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios_deportes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UsuarioDeporte {

    @EmbeddedId
    private UsuarioDeporteId id = new UsuarioDeporteId();

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @MapsId("idDeporte")
    @JoinColumn(name = "id_deporte")
    private Deporte deporte;

    private Integer nivelAutoevaluado; // Del 1 al 10, por ejemplo
    private String rolPreferido;       // Ej: "Delantero", "Base", "Portero"
}