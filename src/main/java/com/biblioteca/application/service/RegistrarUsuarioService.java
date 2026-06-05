package com.biblioteca.application.service;

import com.biblioteca.application.command.RegistrarUsuarioCommand;
import com.biblioteca.application.dto.UsuarioResponse;
import com.biblioteca.application.mapper.UsuarioMapper;
import com.biblioteca.application.port.in.RegistrarUsuarioUseCase;
import com.biblioteca.application.port.out.UsuarioPersistencePort;
import com.biblioteca.domain.usuario.model.Usuario;
import com.biblioteca.domain.usuario.vo.NombreUsuario;
import com.biblioteca.domain.usuario.vo.UsuarioId;
import org.springframework.stereotype.Service;

import java.util.UUID;

public class RegistrarUsuarioService
        implements RegistrarUsuarioUseCase {

    private final UsuarioPersistencePort usuarioPersistencePort;

    private final UsuarioMapper mapper;

    public RegistrarUsuarioService(
            UsuarioPersistencePort usuarioPersistencePort) {
        this.usuarioPersistencePort = usuarioPersistencePort;
        this.mapper = new UsuarioMapper();
    }

    @Override
    public UsuarioResponse ejecutar(
            RegistrarUsuarioCommand command) {

        Usuario usuario = new Usuario(
                new UsuarioId(UUID.randomUUID()),
                new NombreUsuario(command.nombre()));

        Usuario guardado = usuarioPersistencePort.guardar(usuario);

        return mapper.toResponse(guardado);
    }
}