package com.biblioteca.infrastructure.config;

import com.biblioteca.adapter.out.persistence.adapter.LibroPersistenceAdapter;
import com.biblioteca.adapter.out.persistence.adapter.PrestamoPersistenceAdapter;
import com.biblioteca.adapter.out.persistence.adapter.UsuarioPersistenceAdapter;
import com.biblioteca.adapter.out.persistence.repository.LibroJpaRepository;
import com.biblioteca.adapter.out.persistence.repository.PrestamoJpaRepository;
import com.biblioteca.adapter.out.persistence.repository.UsuarioJpaRepository;
import com.biblioteca.application.port.in.*;
import com.biblioteca.application.port.out.*;
import com.biblioteca.application.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public LibroPersistencePort libroPersistencePort(
            LibroJpaRepository repository) {

        return new LibroPersistenceAdapter(
                repository);
    }

    @Bean
    public UsuarioPersistencePort usuarioPersistencePort(
            UsuarioJpaRepository repository) {

        return new UsuarioPersistenceAdapter(
                repository);
    }

    @Bean
    public PrestamoPersistencePort prestamoPersistencePort(
            PrestamoJpaRepository repository) {

        return new PrestamoPersistenceAdapter(
                repository);
    }

    @Bean
    public RegistrarLibroUseCase registrarLibroUseCase(
            LibroPersistencePort libroPersistencePort) {

        return new RegistrarLibroService(
                libroPersistencePort);
    }

    @Bean
    public RegistrarUsuarioUseCase registrarUsuarioUseCase(
            UsuarioPersistencePort usuarioPersistencePort) {

        return new RegistrarUsuarioService(
                usuarioPersistencePort);
    }

    @Bean
    public PrestarLibroUseCase prestarLibroUseCase(
            LibroPersistencePort libroPersistencePort,
            UsuarioPersistencePort usuarioPersistencePort,
            PrestamoPersistencePort prestamoPersistencePort) {

        return new PrestarLibroService(
                libroPersistencePort,
                usuarioPersistencePort,
                prestamoPersistencePort);
    }

    @Bean
    public DevolverLibroUseCase devolverLibroUseCase(
            PrestamoPersistencePort prestamoPersistencePort,
            LibroPersistencePort libroPersistencePort) {

        return new DevolverLibroService(
                prestamoPersistencePort,
                libroPersistencePort);
    }

    @Bean
    public ConsultarPrestamosActivosUseCase consultarPrestamosActivosUseCase(
            PrestamoPersistencePort prestamoPersistencePort) {

        return new ConsultarPrestamosActivosService(
                prestamoPersistencePort);
    }
}
