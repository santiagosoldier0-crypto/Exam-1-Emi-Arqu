package com.biblioteca.layered.repository;

import com.biblioteca.layered.model.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrestamoRepository
        extends JpaRepository<Prestamo, Long> {

    Optional<Prestamo> findByLibroId(Long libroId);

    List<Prestamo> findByUsuarioId(Long usuarioId);

}