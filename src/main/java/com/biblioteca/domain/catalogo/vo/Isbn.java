package com.biblioteca.domain.catalogo.vo;

public record Isbn(String value) {

    public Isbn {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ISBN obligatorio");
        }
    }
}