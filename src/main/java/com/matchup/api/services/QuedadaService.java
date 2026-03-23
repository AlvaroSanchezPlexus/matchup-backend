package com.matchup.api.services;

import com.matchup.api.entities.Quedada;
import com.matchup.api.entities.Deporte;
import com.matchup.api.repositories.QuedadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuedadaService {

    @Autowired
    private QuedadaRepository quedadaRepository;

    public Quedada crearQuedada(Quedada quedada) {
        // Lógica de negocio: Validar que la fecha de inicio es anterior a la de fin
        if (quedada.getFechaHoraInicio().isAfter(quedada.getFechaHoraFin())) {
            throw new RuntimeException("La fecha de inicio no puede ser posterior a la de fin");
        }
        return quedadaRepository.save(quedada);
    }

    public List<Quedada> obtenerTodas() {
        return quedadaRepository.findAll();
    }

    public List<Quedada> filtrarPorDeporte(Deporte deporte) {
        return quedadaRepository.findByDeporte(deporte);
    }
}