package com.example.spring.service;

import com.example.spring.entity.UsuarioNenomonEntity;
import com.example.spring.repository.UsuarioNenomonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioNenomonService {
    @Autowired
    UsuarioNenomonRepository usuarioNenomonRepository;

    public List<UsuarioNenomonEntity> findAll() {
        return (List<UsuarioNenomonEntity>) usuarioNenomonRepository.findAll();
    }

    public UsuarioNenomonEntity findById(Long id) {
        return usuarioNenomonRepository.findById(id).get();
    }

    public UsuarioNenomonEntity save(UsuarioNenomonEntity usuario) {
        return usuarioNenomonRepository.save(usuario);
    }
}
