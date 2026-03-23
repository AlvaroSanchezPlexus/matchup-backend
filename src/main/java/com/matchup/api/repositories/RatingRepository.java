package com.matchup.api.repositories;

import com.matchup.api.entities.Rating;
import com.matchup.api.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {
    // Para ver todas las notas que ha recibido un usuario específico
    List<Rating> findByValorado(Usuario valorado);
}