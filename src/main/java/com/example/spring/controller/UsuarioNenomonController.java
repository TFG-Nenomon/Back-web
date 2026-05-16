package com.example.spring.controller;

import com.example.spring.entity.UsuarioNenomonEntity;
import com.example.spring.service.UsuarioNenomonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarioNenomon")
public class UsuarioNenomonController {
    @Autowired
    private UsuarioNenomonService usuarioNenomonService;

    @GetMapping("/getAll")
    public List<UsuarioNenomonEntity> findAll() {
        return usuarioNenomonService.findAll();
    }

    @PostMapping("/save")
    public UsuarioNenomonEntity save(@RequestBody UsuarioNenomonEntity usuarioNenomon) {
        return usuarioNenomonService.save(usuarioNenomon);
    }
}
