package com.biblioteca.application.mapper;

import com.biblioteca.application.dto.UsuarioResponse;
import com.biblioteca.domain.usuario.model.Usuario;

public class UsuarioMapper {

    public UsuarioResponse toResponse(
            Usuario usuario) {

        return new UsuarioResponse(
                usuario.getId().value(),
                usuario.getNombre().value());
    }
}