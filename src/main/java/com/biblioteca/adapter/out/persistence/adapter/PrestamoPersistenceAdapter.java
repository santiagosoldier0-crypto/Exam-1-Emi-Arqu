package com.biblioteca.adapter.out.persistence.adapter;

import com.biblioteca.adapter.out.persistence.entity.PrestamoJpaEntity;
import com.biblioteca.adapter.out.persistence.repository.PrestamoJpaRepository;
import com.biblioteca.application.port.out.PrestamoPersistencePort;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.prestamo.model.EstadoPrestamo;
import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.vo.PrestamoId;
import com.biblioteca.domain.usuario.vo.UsuarioId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

public class PrestamoPersistenceAdapter
                implements PrestamoPersistencePort {

        private final PrestamoJpaRepository repository;

        public PrestamoPersistenceAdapter(
                        PrestamoJpaRepository repository) {
                this.repository = repository;
        }

        @Override
        public Prestamo guardar(
                        Prestamo prestamo) {

                PrestamoJpaEntity entity = toEntity(prestamo);

                PrestamoJpaEntity saved = repository.save(entity);

                return toDomain(saved);
        }

        @Override
        public Optional<Prestamo> buscarPorId(
                        PrestamoId id) {

                return repository
                                .findById(id.value())
                                .map(this::toDomain);
        }

        @Override
        public List<Prestamo> buscarActivos() {

                return repository
                                .findByEstado("ACTIVO")
                                .stream()
                                .map(this::toDomain)
                                .toList();
        }

        private PrestamoJpaEntity toEntity(
                        Prestamo prestamo) {

                PrestamoJpaEntity entity = new PrestamoJpaEntity();

                entity.setId(
                                prestamo.getId().value());

                entity.setLibroId(
                                prestamo.getLibroId().value());

                entity.setUsuarioId(
                                prestamo.getUsuarioId().value());

                entity.setFechaPrestamo(
                                prestamo.getFechaPrestamo());

                entity.setFechaDevolucion(
                                prestamo.getFechaDevolucion());

                entity.setEstado(
                                prestamo.getEstado().name());

                return entity;
        }

        private Prestamo toDomain(
                        PrestamoJpaEntity entity) {

                return new Prestamo(
                                new PrestamoId(entity.getId()),
                                new LibroId(entity.getLibroId()),
                                new UsuarioId(entity.getUsuarioId()),
                                entity.getFechaPrestamo(),
                                entity.getFechaDevolucion(),
                                EstadoPrestamo.valueOf(
                                                entity.getEstado()));
        }
}