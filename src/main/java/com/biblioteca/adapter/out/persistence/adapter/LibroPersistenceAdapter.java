package com.biblioteca.adapter.out.persistence.adapter;

import com.biblioteca.adapter.out.persistence.entity.LibroJpaEntity;
import com.biblioteca.adapter.out.persistence.repository.LibroJpaRepository;
import com.biblioteca.application.port.out.LibroPersistencePort;
import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.catalogo.vo.Isbn;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.catalogo.vo.TituloLibro;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

public class LibroPersistenceAdapter
                implements LibroPersistencePort {

        private final LibroJpaRepository repository;

        public LibroPersistenceAdapter(
                        LibroJpaRepository repository) {
                this.repository = repository;
        }

        @Override
        public Libro guardar(
                        Libro libro) {

                LibroJpaEntity entity = toEntity(libro);

                LibroJpaEntity saved = repository.save(entity);

                return toDomain(saved);
        }

        @Override
        public Optional<Libro> buscarPorId(
                        LibroId id) {

                return repository
                                .findById(id.value())
                                .map(this::toDomain);
        }

        @Override
        public List<Libro> buscarTodos() {

                return repository
                                .findAll()
                                .stream()
                                .map(this::toDomain)
                                .toList();
        }

        private LibroJpaEntity toEntity(
                        Libro libro) {

                LibroJpaEntity entity = new LibroJpaEntity();

                entity.setId(
                                libro.getId().value());

                entity.setTitulo(
                                libro.getTitulo().value());

                entity.setIsbn(
                                libro.getIsbn().value());

                entity.setDisponible(
                                libro.isDisponible());

                return entity;
        }

        private Libro toDomain(
                        LibroJpaEntity entity) {

                return new Libro(
                                new LibroId(entity.getId()),
                                new TituloLibro(entity.getTitulo()),
                                new Isbn(entity.getIsbn()),
                                entity.isDisponible());
        }
}