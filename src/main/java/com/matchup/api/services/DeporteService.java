package com.matchup.api.services;

import com.matchup.api.entities.Deporte;
import com.matchup.api.repositories.DeporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DeporteService {

    @Autowired
    private DeporteRepository deporteRepository;

    public List<Deporte> listarDeportes() {
        return deporteRepository.findAll();
    }
    
    public Deporte guardarDeporte(Deporte deporte) {
        return deporteRepository.save(deporte);
    }
}