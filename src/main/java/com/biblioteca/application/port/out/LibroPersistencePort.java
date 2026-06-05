package com.biblioteca.application.port.out;

import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.catalogo.vo.LibroId;

import java.util.List;
import java.util.Optional;

public interface LibroPersistencePort {

    Libro guardar(Libro libro);

    Optional<Libro> buscarPorId(LibroId id);

    List<Libro> buscarTodos();
}