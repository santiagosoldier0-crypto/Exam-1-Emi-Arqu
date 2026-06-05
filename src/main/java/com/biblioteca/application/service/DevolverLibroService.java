package com.biblioteca.application.service;

import com.biblioteca.application.command.DevolverLibroCommand;
import com.biblioteca.application.port.in.DevolverLibroUseCase;
import com.biblioteca.application.port.out.LibroPersistencePort;
import com.biblioteca.application.port.out.PrestamoPersistencePort;
import com.biblioteca.domain.catalogo.exception.LibroNoEncontradoException;
import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.prestamo.exception.PrestamoNoEncontradoException;
import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.vo.PrestamoId;

public class DevolverLibroService
        implements DevolverLibroUseCase {

    private final PrestamoPersistencePort prestamoPersistencePort;

    private final LibroPersistencePort libroPersistencePort;

    public DevolverLibroService(
            PrestamoPersistencePort prestamoPersistencePort,
            LibroPersistencePort libroPersistencePort) {
        this.prestamoPersistencePort = prestamoPersistencePort;
        this.libroPersistencePort = libroPersistencePort;
    }

    @Override
    public void ejecutar(
            DevolverLibroCommand command) {

        Prestamo prestamo = prestamoPersistencePort
                .buscarPorId(
                        new PrestamoId(
                                command.prestamoId()))
                .orElseThrow(
                        PrestamoNoEncontradoException::new);

        prestamo.devolver();

        Libro libro = libroPersistencePort
                .buscarPorId(
                        new LibroId(
                                prestamo.getLibroId().value()))
                .orElseThrow(
                        LibroNoEncontradoException::new);

        libro.devolver();

        libroPersistencePort.guardar(libro);

        prestamoPersistencePort.guardar(prestamo);
    }
}