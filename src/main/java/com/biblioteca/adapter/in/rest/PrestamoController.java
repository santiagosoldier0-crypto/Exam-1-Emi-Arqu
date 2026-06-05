package com.biblioteca.adapter.in.rest;

import com.biblioteca.application.command.DevolverLibroCommand;
import com.biblioteca.application.command.PrestarLibroCommand;
import com.biblioteca.application.dto.PrestamoResponse;
import com.biblioteca.application.port.in.ConsultarPrestamosActivosUseCase;
import com.biblioteca.application.port.in.DevolverLibroUseCase;
import com.biblioteca.application.port.in.PrestarLibroUseCase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestarLibroUseCase prestarLibroUseCase;

    private final DevolverLibroUseCase devolverLibroUseCase;

    private final ConsultarPrestamosActivosUseCase consultarPrestamosActivosUseCase;

    public PrestamoController(
            PrestarLibroUseCase prestarLibroUseCase,
            DevolverLibroUseCase devolverLibroUseCase,
            ConsultarPrestamosActivosUseCase consultarPrestamosActivosUseCase) {
        this.prestarLibroUseCase = prestarLibroUseCase;

        this.devolverLibroUseCase = devolverLibroUseCase;

        this.consultarPrestamosActivosUseCase = consultarPrestamosActivosUseCase;
    }

    @PostMapping
    public PrestamoResponse prestarLibro(
            @RequestBody PrestarLibroCommand command) {

        return prestarLibroUseCase
                .ejecutar(command);
    }

    @PutMapping("/devolver")
    public void devolverLibro(
            @RequestBody DevolverLibroCommand command) {

        devolverLibroUseCase
                .ejecutar(command);
    }

    @GetMapping("/activos")
    public List<PrestamoResponse> activos() {

        return consultarPrestamosActivosUseCase
                .ejecutar();
    }
}