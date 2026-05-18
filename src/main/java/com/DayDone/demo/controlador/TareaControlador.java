package com.DayDone.demo.controlador;

import com.DayDone.demo.modelo.Tarea;
import com.DayDone.demo.repositorio.TareaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Clase TareaControlador - Maneja las peticiones HTTP de la aplicacion.
 * Conecta las vistas Thymeleaf con el repositorio de datos.
 */
@Controller
public class TareaControlador {

    // Spring inyecta automaticamente el repositorio
    @Autowired
    private TareaRepositorio repositorio;

    // Muestra la lista de tareas
    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("tareas", repositorio.findAll());
        return "listar";
    }

    // Muestra el formulario para registrar una tarea
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("tarea", new Tarea());
        return "registrar";
    }

    // Guarda la tarea nueva en la base de datos
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Tarea tarea) {
        repositorio.save(tarea);
        return "redirect:/";
    }

    // Elimina una tarea por su ID
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        repositorio.deleteById(id);
        return "redirect:/";
    }

    // Muestra el formulario para editar una tarea existente
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        Tarea tarea = repositorio.findById(id).orElse(null);
        model.addAttribute("tarea", tarea);
        return "registrar";
    }
}