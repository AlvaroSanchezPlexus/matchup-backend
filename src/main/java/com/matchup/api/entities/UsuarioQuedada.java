package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios_quedadas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UsuarioQuedada {

    @EmbeddedId
    private UsuarioQuedadaId id = new UsuarioQuedadaId();

    @ManyToOne
    @MapsId("idUsuario")
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @ManyToOne
    @MapsId("idQuedada")
    @JoinColumn(name = "id_quedada")
    private Quedada quedada;

    private String estadoAsistencia; // "PENDIENTE", "CONFIRMADO", "AUSENTE"
    
    @Column(updatable = false)
    private LocalDateTime fechaConfirmacion = LocalDateTime.now();

	public String getEstadoAsistencia() {
		return estadoAsistencia;
	}

	public void setEstadoAsistencia(String estadoAsistencia) {
		this.estadoAsistencia = estadoAsistencia;
	}
    
    
}