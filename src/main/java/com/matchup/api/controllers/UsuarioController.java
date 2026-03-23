package com.matchup.api.controllers;

import com.matchup.api.entities.Usuario;
import com.matchup.api.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") // Para que Angular no te dé errores de permisos (CORS)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // GET http://localhost:8080/api/usuarios
    @GetMapping
    public List<Usuario> obtenerTodos() {
        return usuarioService.listarTodos();
    }

    // POST http://localhost:8080/api/usuarios
    @PostMapping
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioService.registrar(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }
}