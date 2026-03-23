package com.matchup.api.repositories;

import com.matchup.api.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Spring crea automáticamente la consulta SQL para buscar por email
    Optional<Usuario> findByEmail(String email);
}