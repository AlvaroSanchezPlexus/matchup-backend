package com.matchup.api.repositories;

import com.matchup.api.entities.UsuarioQuedada;
import com.matchup.api.entities.UsuarioQuedadaId;
import com.matchup.api.entities.Quedada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UsuarioQuedadaRepository extends JpaRepository<UsuarioQuedada, UsuarioQuedadaId> {
    // Para ver todos los participantes de un partido concreto
    List<UsuarioQuedada> findByQuedada(Quedada quedada);
}