package com.biblioteca.application.command;

public record RegistrarLibroCommand(
        String titulo,
        String isbn) {
}