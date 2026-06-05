package com.biblioteca.layered.service;

import com.biblioteca.layered.model.Libro;
import com.biblioteca.layered.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(
            LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }

    public List<Libro> obtenerDisponibles() {
        return libroRepository.findByDisponibleTrue();
    }

    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Libro no encontrado"));
    }

    public Libro crear(Libro libro) {

        if (libro.getDisponible() == null) {
            libro.setDisponible(true);
        }

        return libroRepository.save(libro);
    }

}