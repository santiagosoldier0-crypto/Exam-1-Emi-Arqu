package com.biblioteca.domain.usuario.vo;

import java.util.UUID;

public record UsuarioId(UUID value) {

    public UsuarioId {
        if (value == null) {
            throw new IllegalArgumentException("Id obligatorio");
        }
    }
}