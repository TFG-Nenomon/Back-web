package com.example.spring.service;

import com.example.spring.entity.InventarioEntity;
import com.example.spring.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {
    @Autowired
    InventarioRepository inventarioRepository;

    public List<InventarioEntity> findAll() {
        return (List<InventarioEntity>) inventarioRepository.findAll();
    }

    public InventarioEntity findById(Long id) {
        return inventarioRepository.findById(id).get();
    }

    public InventarioEntity save(InventarioEntity inventario) {
        return inventarioRepository.save(inventario);
    }
}
