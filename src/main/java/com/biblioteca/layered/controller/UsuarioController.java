package com.biblioteca.layered.controller;

import com.biblioteca.layered.model.Usuario;
import com.biblioteca.layered.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(
            UsuarioService usuarioService
    ) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public List<Usuario> obtenerTodos() {
        return usuarioService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Usuario obtenerPorId(
            @PathVariable Long id
    ) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    public Usuario crear(
            @RequestBody Usuario usuario
    ) {
        return usuarioService.crear(usuario);
    }

}