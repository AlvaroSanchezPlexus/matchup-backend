package com.matchup.api.controllers;

import com.matchup.api.entities.UsuarioQuedada;
import com.matchup.api.services.UsuarioQuedadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inscripciones")
@CrossOrigin(origins = "*")
public class UsuarioQuedadaController {

    @Autowired
    private UsuarioQuedadaService service;

    @PostMapping("/unirse")
    public UsuarioQuedada apuntarAEvento(@RequestBody UsuarioQuedada inscripcion) {
        return service.apuntarUsuario(inscripcion);
    }
}