package com.example.spring.controller;

import com.example.spring.dto.SaveTeamRequest;
import com.example.spring.entity.UsuarioNenomonEntity;
import com.example.spring.service.UsuarioNenomonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/team/{email}")
    public ResponseEntity<List<Long>> getTeam(@PathVariable String email) {

        return ResponseEntity.ok(
                usuarioNenomonService.getTeamIds(email)
        );
    }

    @PostMapping("/save")
    public ResponseEntity<Void> save(@RequestBody SaveTeamRequest request) {
        usuarioNenomonService.saveTeam(request.getUsername(), request.getTeam());
        return ResponseEntity.ok().build();
    }
}
