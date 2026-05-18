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
    public List<Long> getTeamIds(String email) {

        UsuarioEntity user = usuarioRepository.findByEmail(email);

        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        List<UsuarioNenomonEntity> team =
                usuarioNenomonRepository.findByUsuario(user);

        return team.stream()
                .map(rel -> rel.getNenomon().getId())
                .toList();
    }



    @Transactional
    public void saveTeam(String username, List<NenomonDTO> team) {

        UsuarioEntity user = usuarioRepository.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        usuarioNenomonRepository.deleteByUsuario(user);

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
