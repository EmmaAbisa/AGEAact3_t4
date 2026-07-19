package com.actividad.springbootapplicationsact3.controller;

import com.actividad.springbootapplicationsact3.models.Desarrollador;
import com.actividad.springbootapplicationsact3.service.DesarrolladorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/desarrolladores")
public class DesarrolladorController {

    @Autowired
    private DesarrolladorService desarrolladorService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("desarrolladores", desarrolladorService.listarTodos());
        return "desarrolladores_lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("desarrollador", new Desarrollador());
        return "desarrolladores_form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Desarrollador desarrollador) {
        desarrolladorService.guardar(desarrollador);
        return "redirect:/desarrolladores";
    }
}