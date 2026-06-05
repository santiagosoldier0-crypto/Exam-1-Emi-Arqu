package com.biblioteca.application.service;

import com.biblioteca.application.dto.PrestamoResponse;
import com.biblioteca.application.mapper.PrestamoMapper;
import com.biblioteca.application.port.in.ConsultarPrestamosActivosUseCase;
import com.biblioteca.application.port.out.PrestamoPersistencePort;

import java.util.List;

public class ConsultarPrestamosActivosService
        implements ConsultarPrestamosActivosUseCase {

    private final PrestamoPersistencePort prestamoPersistencePort;

    private final PrestamoMapper mapper;

    public ConsultarPrestamosActivosService(
            PrestamoPersistencePort prestamoPersistencePort) {

        this.prestamoPersistencePort = prestamoPersistencePort;

        this.mapper = new PrestamoMapper();
    }

    @Override
    public List<PrestamoResponse> ejecutar() {

        return prestamoPersistencePort
                .buscarActivos()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}