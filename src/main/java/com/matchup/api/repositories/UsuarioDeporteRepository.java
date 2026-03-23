package com.matchup.api.repositories;

import com.matchup.api.entities.UsuarioDeporte;
import com.matchup.api.entities.UsuarioDeporteId;
import com.matchup.api.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UsuarioDeporteRepository extends JpaRepository<UsuarioDeporte, UsuarioDeporteId> {
    // Para sacar la lista de deportes de un usuario concreto
    List<UsuarioDeporte> findByUsuario(Usuario usuario);
}