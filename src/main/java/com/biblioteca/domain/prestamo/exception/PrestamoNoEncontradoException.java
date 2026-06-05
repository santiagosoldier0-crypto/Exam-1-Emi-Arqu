package com.biblioteca.domain.prestamo.exception;

public class PrestamoNoEncontradoException extends RuntimeException {

    public PrestamoNoEncontradoException() {
        super("Préstamo no encontrado");
    }
}