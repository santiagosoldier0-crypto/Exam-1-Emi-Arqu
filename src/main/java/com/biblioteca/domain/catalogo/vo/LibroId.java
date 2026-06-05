package com.biblioteca.domain.catalogo.vo;

import java.util.UUID;

public record LibroId(UUID value) {

    public LibroId {
        if (value == null) {
            throw new IllegalArgumentException("El id del libro es obligatorio");
        }
    }
}