package com.biblioteca.application.port.in;

import com.biblioteca.application.command.PrestarLibroCommand;
import com.biblioteca.application.dto.PrestamoResponse;

public interface PrestarLibroUseCase {

    PrestamoResponse ejecutar(
            PrestarLibroCommand command);
}