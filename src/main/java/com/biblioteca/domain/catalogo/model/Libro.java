package com.biblioteca.domain.catalogo.model;

import com.biblioteca.domain.prestamo.exception.LibroNoDisponibleException;
import com.biblioteca.domain.catalogo.vo.Isbn;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.catalogo.vo.TituloLibro;

public class Libro {

    private final LibroId id;

    private final TituloLibro titulo;

    private final Isbn isbn;

    private boolean disponible;

    public Libro(
            LibroId id,
            TituloLibro titulo,
            Isbn isbn,
            boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    public void prestar() {

        if (!disponible) {
            throw new LibroNoDisponibleException();
        }

        disponible = false;
    }

    public static Libro crear(
            LibroId id,
            TituloLibro titulo,
            Isbn isbn) {

        return new Libro(
                id,
                titulo,
                isbn,
                true);
    }

    public void devolver() {
        disponible = true;
    }

    public LibroId getId() {
        return id;
    }

    public TituloLibro getTitulo() {
        return titulo;
    }

    public Isbn getIsbn() {
        return isbn;
    }

    public boolean isDisponible() {
        return disponible;
    }
}