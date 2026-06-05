package com.biblioteca.domain.prestamo.repository;

import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.vo.PrestamoId;

import java.util.List;
import java.util.Optional;

public interface PrestamoRepository {

    Prestamo guardar(Prestamo prestamo);

    Optional<Prestamo> buscarPorId(PrestamoId id);

    List<Prestamo> buscarActivos();
}