package com.biblioteca.application.port.in;

import com.biblioteca.application.command.RegistrarLibroCommand;
import com.biblioteca.application.dto.LibroResponse;

public interface RegistrarLibroUseCase {

    LibroResponse ejecutar(
            RegistrarLibroCommand command);
}