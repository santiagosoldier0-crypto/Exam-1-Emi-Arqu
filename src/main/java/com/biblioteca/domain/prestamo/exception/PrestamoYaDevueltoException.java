package com.biblioteca.domain.prestamo.exception;

public class PrestamoYaDevueltoException extends RuntimeException {

    public PrestamoYaDevueltoException() {
        super("El préstamo ya fue devuelto");
    }
}