package com.biblioteca.application.command;

import java.util.UUID;

public record DevolverLibroCommand(
        UUID prestamoId) {
}