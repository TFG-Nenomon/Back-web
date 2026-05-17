package com.example.spring.repository;

import com.example.spring.entity.UsuarioEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends CrudRepository<UsuarioEntity, Long> {
    UsuarioEntity findByEmail(String email);
    UsuarioEntity findByUsername(String username);

}
