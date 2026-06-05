package com.biblioteca.application.port.out;

import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.vo.PrestamoId;

import java.util.List;
import java.util.Optional;

public interface PrestamoPersistencePort {

    Prestamo guardar(Prestamo prestamo);

    Optional<Prestamo> buscarPorId(PrestamoId id);

    List<Prestamo> buscarActivos();
}