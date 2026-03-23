package com.matchup.api.controllers;

import com.matchup.api.entities.UsuarioDeporte;
import com.matchup.api.services.UsuarioDeporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuario-deportes")
@CrossOrigin(origins = "*")
public class UsuarioDeporteController {

    @Autowired
    private UsuarioDeporteService service;

    @PostMapping("/asignar")
    public UsuarioDeporte asignar(@RequestBody UsuarioDeporte usuarioDeporte) {
        return service.asignarDeporteAUsuario(usuarioDeporte);
    }
}