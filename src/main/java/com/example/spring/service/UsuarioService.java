package com.example.spring.service;

import com.example.spring.entity.UsuarioEntity;
import com.example.spring.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public List<UsuarioEntity> findAll() {
        return (List<UsuarioEntity>) usuarioRepository.findAll();
    }

    public UsuarioEntity findById(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public UsuarioEntity findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    public UsuarioEntity save(UsuarioEntity usuario) {
        return usuarioRepository.save(usuario);
    }

    public UsuarioEntity registry(String username, String email, String password) {

        UsuarioEntity user = new UsuarioEntity();

        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));

        return usuarioRepository.save(user);
    }

    public boolean login(String email, String password) {

        UsuarioEntity user = findByEmail(email);

        if (user == null) {
            return false;
        }

        return encoder.matches(password, user.getPassword());
    }
}