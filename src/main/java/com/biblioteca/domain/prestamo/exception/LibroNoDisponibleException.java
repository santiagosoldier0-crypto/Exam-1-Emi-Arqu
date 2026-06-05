package com.biblioteca.domain.prestamo.exception;

public class LibroNoDisponibleException extends RuntimeException {

    public LibroNoDisponibleException() {
        super("El libro no está disponible para préstamo");
    }
}