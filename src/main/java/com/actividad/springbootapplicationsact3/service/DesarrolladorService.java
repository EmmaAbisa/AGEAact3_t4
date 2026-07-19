package com.actividad.springbootapplicationsact3.service;

import com.actividad.springbootapplicationsact3.models.Desarrollador;
import com.actividad.springbootapplicationsact3.repository.DesarrolladorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesarrolladorService {

    @Autowired
    private DesarrolladorRepository desarrolladorRepository;

    public List<Desarrollador> listarTodos() {
        return desarrolladorRepository.findAll();
    }

    public Desarrollador guardar(Desarrollador desarrollador) {
        return desarrolladorRepository.save(desarrollador);
    }
}