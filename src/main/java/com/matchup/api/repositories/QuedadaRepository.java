package com.matchup.api.repositories;

import com.matchup.api.entities.Quedada;
import com.matchup.api.entities.Deporte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuedadaRepository extends JpaRepository<Quedada, Long> {
    // Devuelve todas las quedadas de un deporte específico
    List<Quedada> findByDeporte(Deporte deporte);
}