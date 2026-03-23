package com.matchup.api.services;

import com.matchup.api.entities.UsuarioDeporte;
import com.matchup.api.repositories.UsuarioDeporteRepository;
import com.matchup.api.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioDeporteService {

    @Autowired
    private UsuarioDeporteRepository repository;

    public UsuarioDeporte asignarDeporteAUsuario(UsuarioDeporte usuarioDeporte) {
        // Aquí podrías añadir lógica: ej. un usuario no puede tener más de 5 deportes favoritos
        return repository.save(usuarioDeporte);
    }

    public List<UsuarioDeporte> listarDeportesDeUsuario(Usuario usuario) {
        return repository.findByUsuario(usuario);
    }
}