package com.matchup.api.controllers;

import com.matchup.api.entities.Deporte;
import com.matchup.api.services.DeporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deportes")
@CrossOrigin(origins = "*")
public class DeporteController {

    @Autowired
    private DeporteService deporteService;

    @GetMapping
    public List<Deporte> listar() {
        return deporteService.listarDeportes();
    }

    @PostMapping
    public Deporte crear(@RequestBody Deporte deporte) {
        return deporteService.guardarDeporte(deporte);
    }
}