package com.example.spring.service;

import com.example.spring.entity.NenomonEntity;
import com.example.spring.repository.NenomonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NenomonService {
    @Autowired
    NenomonRepository nenomonRepository;

    public List<NenomonEntity> findAll() {
        return (List<NenomonEntity>) nenomonRepository.findAll();
    }

    public NenomonEntity findById(Long id) {
        return nenomonRepository.findById(id).get();
    }

    public NenomonEntity save(NenomonEntity nenomon) {
        return nenomonRepository.save(nenomon);
    }
    public List<NenomonEntity> getByTipo(String tipo) {
        return nenomonRepository.findByTipo(tipo);
    }
    public List<NenomonEntity> getByNombre(String nombre) {
        return nenomonRepository.findByNameContainingIgnoreCase(nombre);
    }
}
