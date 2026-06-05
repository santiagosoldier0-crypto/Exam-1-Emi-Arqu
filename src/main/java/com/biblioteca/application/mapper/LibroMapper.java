package com.biblioteca.application.mapper;

import com.biblioteca.application.dto.LibroResponse;
import com.biblioteca.domain.catalogo.model.Libro;

public class LibroMapper {

    public LibroResponse toResponse(
            Libro libro) {

        return new LibroResponse(
                libro.getId().value(),
                libro.getTitulo().value(),
                libro.getIsbn().value(),
                libro.isDisponible());
    }
}