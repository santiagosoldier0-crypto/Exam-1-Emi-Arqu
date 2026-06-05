package com.biblioteca.application.service;

import com.biblioteca.application.command.PrestarLibroCommand;
import com.biblioteca.application.dto.PrestamoResponse;
import com.biblioteca.application.mapper.PrestamoMapper;
import com.biblioteca.application.port.in.PrestarLibroUseCase;
import com.biblioteca.application.port.out.LibroPersistencePort;
import com.biblioteca.application.port.out.PrestamoPersistencePort;
import com.biblioteca.application.port.out.UsuarioPersistencePort;
import com.biblioteca.domain.catalogo.exception.LibroNoEncontradoException;
import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.prestamo.model.Prestamo;
import com.biblioteca.domain.prestamo.service.PrestamoDomainService;
import com.biblioteca.domain.usuario.exception.UsuarioNoEncontradoException;
import com.biblioteca.domain.usuario.model.Usuario;
import com.biblioteca.domain.usuario.vo.UsuarioId;

public class PrestarLibroService
        implements PrestarLibroUseCase {

    private final LibroPersistencePort libroPersistencePort;

    private final UsuarioPersistencePort usuarioPersistencePort;

    private final PrestamoPersistencePort prestamoPersistencePort;

    private final PrestamoDomainService prestamoDomainService;

    private final PrestamoMapper mapper;

    public PrestarLibroService(
            LibroPersistencePort libroPersistencePort,
            UsuarioPersistencePort usuarioPersistencePort,
            PrestamoPersistencePort prestamoPersistencePort) {

        this.libroPersistencePort = libroPersistencePort;
        this.usuarioPersistencePort = usuarioPersistencePort;
        this.prestamoPersistencePort = prestamoPersistencePort;

        this.prestamoDomainService = new PrestamoDomainService();

        this.mapper = new PrestamoMapper();
    }

    @Override
    public PrestamoResponse ejecutar(
            PrestarLibroCommand command) {

        Libro libro = libroPersistencePort
                .buscarPorId(
                        new LibroId(command.libroId()))
                .orElseThrow(
                        LibroNoEncontradoException::new);

        Usuario usuario = usuarioPersistencePort
                .buscarPorId(
                        new UsuarioId(command.usuarioId()))
                .orElseThrow(
                        UsuarioNoEncontradoException::new);

        Prestamo prestamo = prestamoDomainService
                .crearPrestamo(
                        libro,
                        usuario);

        libroPersistencePort.guardar(libro);

        Prestamo guardado = prestamoPersistencePort
                .guardar(prestamo);

        return mapper.toResponse(guardado);
    }
}