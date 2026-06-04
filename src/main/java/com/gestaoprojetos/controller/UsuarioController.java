package com.gestaoprojetos.controller;

import com.gestaoprojetos.model.Usuario;
import com.gestaoprojetos.enums.Perfil;
import com.gestaoprojetos.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("perfis", Perfil.values());
        return "usuarios/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("usuario") Usuario usuario, Model model) {
        try {
            usuarioService.salvar(usuario);
            return "redirect:/usuarios";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("perfis", Perfil.values());
            return "usuarios/formulario";
        }
    }

    @GetMapping("/editar/{id:[0-9]+}")
    public String editarFormulario(@PathVariable("id") Long id, Model model) {
        try {
            model.addAttribute("usuario", usuarioService.buscarPorId(id));
            model.addAttribute("perfis", Perfil.values());
            return "usuarios/formulario";
        } catch (IllegalArgumentException e) {
            return "redirect:/usuarios";
        }
    }

    @GetMapping("/deletar/{id:[0-9]+}")
    public String deletar(@PathVariable("id") Long id) {
        try {
            usuarioService.deletar(id);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/usuarios";
    }
}