package com.biblioteca.application.command;

import java.util.UUID;

public record PrestarLibroCommand(
        UUID libroId,
        UUID usuarioId) {
}