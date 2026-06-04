package com.gestaoprojetos.controller;

import com.gestaoprojetos.model.Equipe;
import com.gestaoprojetos.service.EquipeService;
import com.gestaoprojetos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/equipes")
public class EquipeController {

    private final EquipeService equipeService;
    private final UsuarioService usuarioService;

    @Autowired
    public EquipeController(EquipeService equipeService, UsuarioService usuarioService) {
        this.equipeService = equipeService;
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("equipes", equipeService.listarTodos());
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "equipes/lista";
    }

    @GetMapping("/nova")
    public String novaFormulario(Model model) {
        model.addAttribute("equipe", new Equipe());
        return "equipes/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("equipe") Equipe equipe, Model model) {
        try {
            equipeService.salvar(equipe);
            return "redirect:/equipes";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "equipes/formulario";
        }
    }

    @PostMapping("/{id:[0-9]+}/adicionar-membro")
    public String adicionarMembro(@PathVariable("id") Long id, @RequestParam("usuarioId") Long usuarioId) {
        try {
            equipeService.adicionarMembro(id, usuarioId);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/equipes";
    }

    @PostMapping("/{id:[0-9]+}/remover-membro")
    public String removerMembro(@PathVariable("id") Long id, @RequestParam("usuarioId") Long usuarioId) {
        try {
            equipeService.removerMembro(id, usuarioId);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/equipes";
    }

    @GetMapping("/deletar/{id:[0-9]+}")
    public String deletar(@PathVariable("id") Long id) {
        try {
            equipeService.deletar(id);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/equipes";
    }
}