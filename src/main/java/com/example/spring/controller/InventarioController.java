package com.example.spring.controller;

import com.example.spring.entity.InventarioEntity;
import com.example.spring.service.InventarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventario")
public class InventarioController {
    @Autowired
    private InventarioService inventarioService;

    @GetMapping("/getAll")
    public List<InventarioEntity> findAll() {
        return inventarioService.findAll();
    }

    @PostMapping("/save")
    public InventarioEntity save(@RequestBody InventarioEntity inventario) {
        return inventarioService.save(inventario);
    }
}
