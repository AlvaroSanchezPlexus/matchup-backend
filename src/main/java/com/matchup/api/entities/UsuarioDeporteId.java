package com.matchup.api.entities;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class UsuarioDeporteId implements Serializable {
    private Long idUsuario;
    private Long idDeporte;
}