package com.biblioteca.adapter.out.persistence.repository;

import com.biblioteca.adapter.out.persistence.entity.UsuarioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UsuarioJpaRepository
        extends JpaRepository<UsuarioJpaEntity, UUID> {
}