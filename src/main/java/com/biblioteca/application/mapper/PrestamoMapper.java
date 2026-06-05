package com.biblioteca.application.mapper;

import com.biblioteca.application.dto.PrestamoResponse;
import com.biblioteca.domain.prestamo.model.Prestamo;

public class PrestamoMapper {

    public PrestamoResponse toResponse(
            Prestamo prestamo) {

        return new PrestamoResponse(
                prestamo.getId().value(),
                prestamo.getLibroId().value(),
                prestamo.getUsuarioId().value(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucion(),
                prestamo.getEstado().name());
    }
}