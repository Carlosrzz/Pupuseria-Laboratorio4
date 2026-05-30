package com.Pupuseria_Laboratorio4.controllers;

import com.Pupuseria_Laboratorio4.models.Categoria;
import com.Pupuseria_Laboratorio4.models.Pupusa;
import com.Pupuseria_Laboratorio4.repositories.CategoriaRepository;
import com.Pupuseria_Laboratorio4.repositories.PupusaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PupuseriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private PupusaRepository pupusaRepository;

    // Listado principal (Home) - Muestra la tabla de platillos [cite: 10]
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pupusas", pupusaRepository.findAll());
        return "home";
    }

    // --- CRUD CATEGORÍAS [cite: 17] ---
    @GetMapping("/categorias")
    public String listarCategorias(Model model) {
        model.addAttribute("categorias", categoriaRepository.findAll());
        model.addAttribute("nuevaCategoria", new Categoria());
        return "categorias";
    }

    @PostMapping("/categorias/guardar")
    public String guardarCategoria(@ModelAttribute Categoria categoria) {
        categoriaRepository.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/categorias/eliminar/{id}")
    public String eliminarCategoria(@PathVariable Long id) {
        categoriaRepository.deleteById(id);
        return "redirect:/categorias";
    }

    // --- CRUD COMIDAS/PUPUSAS [cite: 18] ---
    @GetMapping("/pupusas/nuevo")
    public String formularioPupusa(Model model) {
        model.addAttribute("pupusa", new Pupusa());
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "formulario-pupusa";
    }

    @PostMapping("/pupusas/guardar")
    public String guardarPupusa(@ModelAttribute Pupusa pupusa) {
        pupusaRepository.save(pupusa);
        return "redirect:/";
    }

    @GetMapping("/pupusas/editar/{id}")
    public String editarPupusa(@PathVariable Long id, Model model) {
        Pupusa pupusa = pupusaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Id inválido"));
        model.addAttribute("pupusa", pupusa);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "formulario-pupusa";
    }

    @GetMapping("/pupusas/eliminar/{id}")
    public String eliminarPupusa(@PathVariable Long id) {
        pupusaRepository.deleteById(id);
        return "redirect:/";
    }
}