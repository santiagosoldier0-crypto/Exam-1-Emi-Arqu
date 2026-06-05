package com.biblioteca.domain.usuario.vo;

public record NombreUsuario(String value) {

    public NombreUsuario {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
    }
}