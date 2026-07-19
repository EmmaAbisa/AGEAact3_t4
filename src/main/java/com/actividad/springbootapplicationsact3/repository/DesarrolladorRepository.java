package com.actividad.springbootapplicationsact3.repository;

import com.actividad.springbootapplicationsact3.models.Desarrollador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesarrolladorRepository extends JpaRepository<Desarrollador, Integer> {
}