package com.biblioteca.adapter.in.rest;

import com.biblioteca.application.command.RegistrarLibroCommand;
import com.biblioteca.application.dto.LibroResponse;
import com.biblioteca.application.port.in.RegistrarLibroUseCase;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final RegistrarLibroUseCase registrarLibroUseCase;

    public LibroController(
            RegistrarLibroUseCase registrarLibroUseCase) {
        this.registrarLibroUseCase = registrarLibroUseCase;
    }

    @PostMapping
    public LibroResponse registrar(
            @RequestBody RegistrarLibroCommand command) {

        return registrarLibroUseCase
                .ejecutar(command);
    }
}