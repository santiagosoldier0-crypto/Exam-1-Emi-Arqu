package com.biblioteca.application.port.in;

import com.biblioteca.application.dto.PrestamoResponse;

import java.util.List;

public interface ConsultarPrestamosActivosUseCase {

    List<PrestamoResponse> ejecutar();
}