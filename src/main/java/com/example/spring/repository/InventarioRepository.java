package com.example.spring.repository;

import com.example.spring.entity.InventarioEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventarioRepository extends CrudRepository<InventarioEntity, Long> {
}
