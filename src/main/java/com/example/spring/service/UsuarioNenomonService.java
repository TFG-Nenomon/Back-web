package com.example.spring.service;

import com.example.spring.dto.NenomonDTO;
import com.example.spring.entity.NenomonEntity;
import com.example.spring.entity.UsuarioEntity;
import com.example.spring.entity.UsuarioNenomonEntity;
import com.example.spring.repository.NenomonRepository;
import com.example.spring.repository.UsuarioNenomonRepository;
import com.example.spring.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioNenomonService {
    @Autowired
    UsuarioNenomonRepository usuarioNenomonRepository;
    @Autowired
    UsuarioRepository usuarioRepository;
    @Autowired
    NenomonRepository nenomonRepository;

    public List<UsuarioNenomonEntity> findAll() {
        return (List<UsuarioNenomonEntity>) usuarioNenomonRepository.findAll();
    }

    public UsuarioNenomonEntity findById(Long id) {
        return usuarioNenomonRepository.findById(id).get();
    }
    @Transactional
    public void saveTeam(String username, List<NenomonDTO> team) {

        UsuarioEntity user = usuarioRepository.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        // borrar equipo anterior
        usuarioNenomonRepository.deleteByUsuario(user);

        // insertar nuevo equipo
        for (NenomonDTO nombre : team) {

            NenomonEntity neno = nenomonRepository.findByName(nombre.getNombre());

            if (neno != null) {
                UsuarioNenomonEntity rel = new UsuarioNenomonEntity();
                rel.setUsuario(user);
                rel.setNenomon(neno);

                usuarioNenomonRepository.save(rel);
            }
        }
    }
}
