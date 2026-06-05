package com.biblioteca.application.dto;

import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String nombre) {
}