package com.biblioteca.domain.usuario.repository;

import com.biblioteca.domain.usuario.model.Usuario;
import com.biblioteca.domain.usuario.vo.UsuarioId;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {

    Usuario guardar(Usuario usuario);

    Optional<Usuario> buscarPorId(UsuarioId id);

    List<Usuario> buscarTodos();
}