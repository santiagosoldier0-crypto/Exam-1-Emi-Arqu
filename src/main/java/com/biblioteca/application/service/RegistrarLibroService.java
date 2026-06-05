package com.biblioteca.application.service;

import com.biblioteca.application.command.RegistrarLibroCommand;
import com.biblioteca.application.dto.LibroResponse;
import com.biblioteca.application.mapper.LibroMapper;
import com.biblioteca.application.port.in.RegistrarLibroUseCase;
import com.biblioteca.application.port.out.LibroPersistencePort;
import com.biblioteca.domain.catalogo.model.Libro;
import com.biblioteca.domain.catalogo.vo.Isbn;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.catalogo.vo.TituloLibro;
import org.springframework.stereotype.Service;

import java.util.UUID;

public class RegistrarLibroService
        implements RegistrarLibroUseCase {

    private final LibroPersistencePort libroPersistencePort;

    private final LibroMapper mapper;

    public RegistrarLibroService(
            LibroPersistencePort libroPersistencePort) {
        this.libroPersistencePort = libroPersistencePort;
        this.mapper = new LibroMapper();
    }

    @Override
    public LibroResponse ejecutar(
            RegistrarLibroCommand command) {

        Libro libro = Libro.crear(
                new LibroId(UUID.randomUUID()),
                new TituloLibro(command.titulo()),
                new Isbn(command.isbn()));

        Libro guardado = libroPersistencePort.guardar(libro);

        return mapper.toResponse(guardado);
    }
}