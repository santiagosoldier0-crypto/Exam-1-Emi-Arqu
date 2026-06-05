package com.biblioteca.layered.controller;

import com.biblioteca.layered.dto.PrestamoRequest;
import com.biblioteca.layered.model.Prestamo;
import com.biblioteca.layered.service.PrestamoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(
            PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @GetMapping
    public List<Prestamo> obtenerTodos() {
        return prestamoService.obtenerTodos();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Prestamo> obtenerPorUsuario(
            @PathVariable Long usuarioId) {
        return prestamoService.obtenerPorUsuario(usuarioId);
    }

    @PostMapping
    public Prestamo prestarLibro(
            @RequestBody PrestamoRequest request) {
        return prestamoService.prestarLibro(
                request.getUsuarioId(),
                request.getLibroId());
    }

    @PutMapping("/devolver/{libroId}")
    public String devolverLibro(
            @PathVariable Long libroId) {
        prestamoService.devolverLibro(libroId);

        return "Libro devuelto correctamente";
    }

}