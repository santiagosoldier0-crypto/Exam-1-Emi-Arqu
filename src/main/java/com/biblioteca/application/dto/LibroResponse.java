package com.biblioteca.application.dto;

import java.util.UUID;

public record LibroResponse(
        UUID id,
        String titulo,
        String isbn,
        boolean disponible) {
}