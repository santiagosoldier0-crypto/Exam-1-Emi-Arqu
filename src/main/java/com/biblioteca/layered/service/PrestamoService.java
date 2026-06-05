package com.biblioteca.layered.service;

import com.biblioteca.layered.model.Libro;
import com.biblioteca.layered.model.Prestamo;
import com.biblioteca.layered.model.Usuario;
import com.biblioteca.layered.repository.LibroRepository;
import com.biblioteca.layered.repository.PrestamoRepository;
import com.biblioteca.layered.repository.UsuarioRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PrestamoService {

        private final PrestamoRepository prestamoRepository;

        private final LibroRepository libroRepository;

        private final UsuarioRepository usuarioRepository;

        public PrestamoService(
                        PrestamoRepository prestamoRepository,
                        LibroRepository libroRepository,
                        UsuarioRepository usuarioRepository) {
                this.prestamoRepository = prestamoRepository;
                this.libroRepository = libroRepository;
                this.usuarioRepository = usuarioRepository;
        }

        public List<Prestamo> obtenerTodos() {
                return prestamoRepository.findAll();
        }

        public List<Prestamo> obtenerPorUsuario(Long usuarioId) {
                return prestamoRepository.findByUsuarioId(usuarioId);
        }

        public Prestamo prestarLibro(
                        Long usuarioId,
                        Long libroId) {

                Usuario usuario = usuarioRepository.findById(usuarioId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Usuario no encontrado"));

                Libro libro = libroRepository.findById(libroId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Libro no encontrado"));

                if (!libro.getDisponible()) {

                        throw new RuntimeException(
                                        "Libro no disponible");

                }

                Prestamo prestamo = new Prestamo();

                prestamo.setUsuarioId(
                                usuario.getId());

                prestamo.setLibroId(
                                libro.getId());

                prestamo.setFechaPrestamo(
                                LocalDate.now());

                libro.setDisponible(false);

                libroRepository.save(libro);

                return prestamoRepository.save(
                                prestamo);

        }

        public void devolverLibro(
                        Long libroId) {

                Libro libro = libroRepository.findById(libroId)
                                .orElseThrow(() -> new RuntimeException(
                                                "Libro no encontrado"));

                libro.setDisponible(true);

                libroRepository.save(libro);

        }

}