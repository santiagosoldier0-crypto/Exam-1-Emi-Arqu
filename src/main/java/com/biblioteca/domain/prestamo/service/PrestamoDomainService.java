package com.biblioteca.domain.prestamo.service;

import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.vo.PrestamoId;
import com.biblioteca.domain.usuario.model.Usuario;

import java.util.UUID;

public class PrestamoDomainService {

    public Prestamo crearPrestamo(
            Libro libro,
            Usuario usuario) {

        libro.prestar();

        return Prestamo.crear(
                new PrestamoId(UUID.randomUUID()),
                libro.getId(),
                usuario.getId());
    }
}