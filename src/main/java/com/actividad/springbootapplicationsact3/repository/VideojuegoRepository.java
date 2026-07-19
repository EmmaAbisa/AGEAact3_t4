package com.actividad.springbootapplicationsact3.repository;

import com.actividad.springbootapplicationsact3.models.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideojuegoRepository extends JpaRepository<Videojuego, Integer> {
}