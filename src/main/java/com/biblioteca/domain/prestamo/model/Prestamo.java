package com.biblioteca.domain.prestamo.model;

import com.biblioteca.domain.prestamo.exception.PrestamoYaDevueltoException;
import com.biblioteca.domain.catalogo.vo.LibroId;
import com.biblioteca.domain.prestamo.vo.PrestamoId;
import com.biblioteca.domain.usuario.vo.UsuarioId;

import java.time.LocalDate;

public class Prestamo {

    private final PrestamoId id;

    private final LibroId libroId;

    private final UsuarioId usuarioId;

    private final LocalDate fechaPrestamo;

    private LocalDate fechaDevolucion;

    private EstadoPrestamo estado;

    /**
     * Constructor completo para reconstrucción
     */
    public Prestamo(
            PrestamoId id,
            LibroId libroId,
            UsuarioId usuarioId,
            LocalDate fechaPrestamo,
            LocalDate fechaDevolucion,
            EstadoPrestamo estado) {
        this.id = id;
        this.libroId = libroId;
        this.usuarioId = usuarioId;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
    }

    /**
     * Factory para nuevos préstamos
     */
    public static Prestamo crear(
            PrestamoId id,
            LibroId libroId,
            UsuarioId usuarioId) {

        return new Prestamo(
                id,
                libroId,
                usuarioId,
                LocalDate.now(),
                null,
                EstadoPrestamo.ACTIVO);
    }

    public void devolver() {

        if (estado == EstadoPrestamo.DEVUELTO) {
            throw new PrestamoYaDevueltoException();
        }

        estado = EstadoPrestamo.DEVUELTO;
        fechaDevolucion = LocalDate.now();
    }

    public PrestamoId getId() {
        return id;
    }

    public LibroId getLibroId() {
        return libroId;
    }

    public UsuarioId getUsuarioId() {
        return usuarioId;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }
}