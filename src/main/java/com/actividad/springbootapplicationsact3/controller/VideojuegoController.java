package com.actividad.springbootapplicationsact3.controller;

import com.actividad.springbootapplicationsact3.models.Videojuego;
import com.actividad.springbootapplicationsact3.service.DesarrolladorService;
import com.actividad.springbootapplicationsact3.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    @Autowired
    private DesarrolladorService desarrolladorService;

    // LEER (listar todos)
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("videojuegos", videojuegoService.listarTodos());
        return "videojuegos_lista";
    }

    // Mostrar formulario para CREAR
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("videojuego", new Videojuego());
        model.addAttribute("desarrolladores", desarrolladorService.listarTodos());
        return "videojuegos_form";
    }

    // CREAR (guardar el nuevo)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Videojuego videojuego) {
        videojuegoService.guardar(videojuego);
        return "redirect:/videojuegos";
    }

    // Mostrar formulario para EDITAR
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Integer id, Model model) {
        Videojuego videojuego = videojuegoService.buscarPorId(id);
        model.addAttribute("videojuego", videojuego);
        model.addAttribute("desarrolladores", desarrolladorService.listarTodos());
        return "videojuegos_form";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        videojuegoService.eliminar(id);
        return "redirect:/videojuegos";
    }
}