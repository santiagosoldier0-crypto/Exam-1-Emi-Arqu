package com.biblioteca.domain.usuario.model;

import com.biblioteca.domain.usuario.vo.NombreUsuario;
import com.biblioteca.domain.usuario.vo.UsuarioId;

public class Usuario {

    private final UsuarioId id;

    private final NombreUsuario nombre;

    public Usuario(
            UsuarioId id,
            NombreUsuario nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public UsuarioId getId() {
        return id;
    }

    public NombreUsuario getNombre() {
        return nombre;
    }
}