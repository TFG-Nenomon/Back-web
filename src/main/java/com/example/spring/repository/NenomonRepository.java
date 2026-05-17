package com.example.spring.repository;

import com.example.spring.entity.NenomonEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NenomonRepository extends CrudRepository<NenomonEntity, Long> {
    List<NenomonEntity> findByTipo(String tipo);
    List<NenomonEntity> findByNameContainingIgnoreCase(String nombre);
    NenomonEntity findByName(String nombre);
}
