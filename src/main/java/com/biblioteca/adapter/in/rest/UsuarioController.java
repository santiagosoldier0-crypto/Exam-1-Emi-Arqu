package com.biblioteca.adapter.in.rest;

import com.biblioteca.application.command.RegistrarUsuarioCommand;
import com.biblioteca.application.dto.UsuarioResponse;
import com.biblioteca.application.port.in.RegistrarUsuarioUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;

    public UsuarioController(
            RegistrarUsuarioUseCase registrarUsuarioUseCase) {
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
    }

    @PostMapping
    public UsuarioResponse registrar(
            @RequestBody RegistrarUsuarioCommand command) {

        return registrarUsuarioUseCase
                .ejecutar(command);
    }
}