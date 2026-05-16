package com.example.spring.controller;

import com.example.spring.entity.LoginRequest;
import com.example.spring.entity.UsuarioEntity;
import com.example.spring.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/getAll")
    public List<UsuarioEntity> findAll() {
        return usuarioService.findAll();
    }

    @GetMapping("/getUser")
    public UsuarioEntity getUser(@RequestParam String email) {
        return usuarioService.findByEmail(email);
    }

    @PostMapping("/save")
    public UsuarioEntity save(@RequestBody UsuarioEntity usuario) {
        return usuarioService.save(usuario);
    }

    @PostMapping("/registry")
    public UsuarioEntity registry(@RequestBody UsuarioEntity usuario) {
        return usuarioService.registry(
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getPassword()
        );
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        boolean loginCorrecto = usuarioService.login(
                request.getEmail(),
                request.getPassword()
        );

        if (loginCorrecto) {
            return ResponseEntity.ok("{\"message\":\"Login correcto\"}");
        } else {
            return ResponseEntity.status(401)
                    .body("{\"message\":\"Usuario o contraseña incorrectos\"}");
        }
    }
}