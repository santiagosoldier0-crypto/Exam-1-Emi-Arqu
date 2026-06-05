package com.biblioteca.adapter.out.persistence.adapter;

import com.biblioteca.adapter.out.persistence.entity.UsuarioJpaEntity;
import com.biblioteca.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.biblioteca.application.port.out.UsuarioPersistencePort;
import com.biblioteca.domain.usuario.model.Usuario;
import com.biblioteca.domain.usuario.vo.NombreUsuario;
import com.biblioteca.domain.usuario.vo.UsuarioId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

public class UsuarioPersistenceAdapter
                implements UsuarioPersistencePort {

        private final UsuarioJpaRepository repository;

        public UsuarioPersistenceAdapter(
                        UsuarioJpaRepository repository) {
                this.repository = repository;
        }

        @Override
        public Usuario guardar(
                        Usuario usuario) {

                UsuarioJpaEntity entity = toEntity(usuario);

                UsuarioJpaEntity saved = repository.save(entity);

                return toDomain(saved);
        }

        @Override
        public Optional<Usuario> buscarPorId(
                        UsuarioId id) {

                return repository
                                .findById(id.value())
                                .map(this::toDomain);
        }

        @Override
        public List<Usuario> buscarTodos() {

                return repository
                                .findAll()
                                .stream()
                                .map(this::toDomain)
                                .toList();
        }

        private UsuarioJpaEntity toEntity(
                        Usuario usuario) {

                UsuarioJpaEntity entity = new UsuarioJpaEntity();

                entity.setId(
                                usuario.getId().value());

                entity.setNombre(
                                usuario.getNombre().value());

                return entity;
        }

        private Usuario toDomain(
                        UsuarioJpaEntity entity) {

                return new Usuario(
                                new UsuarioId(entity.getId()),
                                new NombreUsuario(entity.getNombre()));
        }
}