package com.example.spring.controller;

import com.example.spring.entity.NenomonEntity;
import com.example.spring.service.NenomonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nenomon")
public class NenomonController {
    @Autowired
    private NenomonService nenomonService;

    @GetMapping("/getAll")
    public List<NenomonEntity> findAll() {
        return nenomonService.findAll();
    }

    @PostMapping("/save")
    public NenomonEntity save(@RequestBody NenomonEntity nenomon) {
        return nenomonService.save(nenomon);
    }

    @GetMapping("/tipo/{tipo}")
    public List<NenomonEntity> findByTipo(@PathVariable String tipo) {
        return nenomonService.getByTipo(tipo);
    }
    @GetMapping("/nombre/{nombre}")
    public List<NenomonEntity> findByNombre(@PathVariable String nombre) {
        return nenomonService.getByNombre(nombre);
    }
}