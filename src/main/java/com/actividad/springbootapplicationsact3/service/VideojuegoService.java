package com.actividad.springbootapplicationsact3.service;

import com.actividad.springbootapplicationsact3.models.Videojuego;
import com.actividad.springbootapplicationsact3.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository videojuegoRepository;

    public List<Videojuego> listarTodos() {
        return videojuegoRepository.findAll();
    }

    public Videojuego buscarPorId(Integer id) {
        return videojuegoRepository.findById(id).orElse(null);
    }

    public Videojuego guardar(Videojuego videojuego) {
        return videojuegoRepository.save(videojuego);
    }

    public void eliminar(Integer id) {
        videojuegoRepository.deleteById(id);
    }
}