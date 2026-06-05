package com.biblioteca.adapter.out.persistence.repository;

import com.biblioteca.adapter.out.persistence.entity.LibroJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LibroJpaRepository
        extends JpaRepository<LibroJpaEntity, UUID> {
}