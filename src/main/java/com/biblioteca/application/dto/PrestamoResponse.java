package com.biblioteca.application.dto;

import java.time.LocalDate;
import java.util.UUID;

public record PrestamoResponse(
        UUID id,
        UUID libroId,
        UUID usuarioId,
        LocalDate fechaPrestamo,
        LocalDate fechaDevolucion,
        String estado) {
}