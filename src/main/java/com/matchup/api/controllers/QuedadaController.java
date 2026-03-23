package com.matchup.api.controllers;

import com.matchup.api.entities.Quedada;
import com.matchup.api.services.QuedadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quedadas")
@CrossOrigin(origins = "*")
public class QuedadaController {

    @Autowired
    private QuedadaService quedadaService;

    @GetMapping
    public List<Quedada> listarTodas() {
        return quedadaService.obtenerTodas();
    }

    @PostMapping
    public Quedada crear(@RequestBody Quedada quedada) {
        return quedadaService.crearQuedada(quedada);
    }
}