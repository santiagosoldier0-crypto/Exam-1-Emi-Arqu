package com.biblioteca.layered.repository;

import com.biblioteca.layered.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository
        extends JpaRepository<Libro, Long> {

    List<Libro> findByDisponibleTrue();

}