package com.example.spring.repository;

import com.example.spring.entity.UsuarioEntity;
import com.example.spring.entity.UsuarioNenomonEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioNenomonRepository extends CrudRepository<UsuarioNenomonEntity, Long> {
    void deleteByUsuario(UsuarioEntity usuario);
    List<UsuarioNenomonEntity> findByUsuario(UsuarioEntity usuario);

}
