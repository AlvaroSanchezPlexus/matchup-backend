package com.matchup.api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "quedadas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Quedada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idQuedada;

    // Relación: Muchas quedadas pueden ser de UN deporte (M:1)
    @ManyToOne
    @JoinColumn(name = "id_deporte", nullable = false)
    private Deporte deporte;

    // Relación: Muchas quedadas pueden ser organizadas por UN usuario (M:1)
    @ManyToOne
    @JoinColumn(name = "id_organizador", nullable = false)
    private Usuario organizador;

    @Column(nullable = false)
    private LocalDateTime fechaHoraInicio;

    @Column(nullable = false)
    private LocalDateTime fechaHoraFin;

    private String ubicacionNombre;
    private Double ubicacionLatitud;
    private Double ubicacionLongitud;

    @Column(nullable = false)
    private Integer numJugadoresTotal;

    @Column(nullable = false)
    private Boolean esPublica = true;

	public LocalDateTime getFechaHoraFin() {
		return fechaHoraFin;
	}

	public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
		this.fechaHoraFin = fechaHoraFin;
	}

	public LocalDateTime getFechaHoraInicio() {
		return fechaHoraInicio;
	}

	public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
		this.fechaHoraInicio = fechaHoraInicio;
	}
    
    
}