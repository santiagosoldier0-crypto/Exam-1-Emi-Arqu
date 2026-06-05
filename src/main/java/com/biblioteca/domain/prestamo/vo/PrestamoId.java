package com.biblioteca.domain.prestamo.vo;

import java.util.UUID;

public record PrestamoId(UUID value) {

    public PrestamoId {
        if (value == null) {
            throw new IllegalArgumentException("Id obligatorio");
        }
    }
}