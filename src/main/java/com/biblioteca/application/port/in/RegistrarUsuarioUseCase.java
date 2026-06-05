package com.biblioteca.application.port.in;

import com.biblioteca.application.command.RegistrarUsuarioCommand;
import com.biblioteca.application.dto.UsuarioResponse;

public interface RegistrarUsuarioUseCase {

    UsuarioResponse ejecutar(
            RegistrarUsuarioCommand command);
}