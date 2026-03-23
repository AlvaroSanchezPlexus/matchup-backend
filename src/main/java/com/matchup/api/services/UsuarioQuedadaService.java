package com.matchup.api.services;

import com.matchup.api.entities.UsuarioQuedada;
import com.matchup.api.entities.UsuarioQuedadaId;
import com.matchup.api.repositories.UsuarioQuedadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioQuedadaService {

    @Autowired
    private UsuarioQuedadaRepository repository;

    public UsuarioQuedada apuntarUsuario(UsuarioQuedada registro) {
        // Por defecto, al apuntarse el estado es "CONFIRMADO" o "PENDIENTE"
        if (registro.getEstadoAsistencia() == null) {
            registro.setEstadoAsistencia("CONFIRMADO");
        }
        return repository.save(registro);
    }

    public List<UsuarioQuedada> listarParticipantesPorQuedada(Long idQuedada) {
        // Aquí podrías filtrar usando el repositorio
        return repository.findAll(); 
    }
}