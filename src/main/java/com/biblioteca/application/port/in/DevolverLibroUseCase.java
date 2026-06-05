package com.biblioteca.application.port.in;

import com.biblioteca.application.command.DevolverLibroCommand;

public interface DevolverLibroUseCase {

    void ejecutar(
            DevolverLibroCommand command);
}