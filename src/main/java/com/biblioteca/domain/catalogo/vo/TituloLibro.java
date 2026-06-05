package com.biblioteca.domain.catalogo.vo;

public record TituloLibro(String value) {

    public TituloLibro {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Título obligatorio");
        }
    }
}