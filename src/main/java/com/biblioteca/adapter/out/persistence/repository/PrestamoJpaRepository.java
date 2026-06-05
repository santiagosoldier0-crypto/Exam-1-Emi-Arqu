package com.biblioteca.adapter.out.persistence.repository;

import com.biblioteca.adapter.out.persistence.entity.PrestamoJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PrestamoJpaRepository
        extends JpaRepository<PrestamoJpaEntity, UUID> {

    List<PrestamoJpaEntity> findByEstado(String estado);
}