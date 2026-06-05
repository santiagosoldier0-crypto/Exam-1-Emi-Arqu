package com.biblioteca.layered.dto;

import java.time.LocalDate;

public class PrestamoResponse {

    private Long id;

    private Long usuarioId;

    private Long libroId;

    private LocalDate fechaPrestamo;

    public PrestamoResponse() {
    }

    public PrestamoResponse(
            Long id,
            Long usuarioId,
            Long libroId,
            LocalDate fechaPrestamo
    ) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.libroId = libroId;
        this.fechaPrestamo = fechaPrestamo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getLibroId() {
        return libroId;
    }

    public void setLibroId(Long libroId) {
        this.libroId = libroId;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }
}