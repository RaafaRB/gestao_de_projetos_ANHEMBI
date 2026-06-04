package com.gestaoprojetos.controller;

import com.gestaoprojetos.model.Tarefa;
import com.gestaoprojetos.enums.StatusTarefa;
import com.gestaoprojetos.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    @Autowired
    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("tarefa") Tarefa tarefa) {
        try {
            tarefaService.salvar(tarefa);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + tarefa.getProjeto().getId();
    }

    @PostMapping("/{id:[0-9]+}/alterar-status")
    public String alterarStatus(@PathVariable("id") Long id,
                                 @RequestParam("status") StatusTarefa status,
                                 @RequestParam("projetoId") Long projetoId) {
        try {
            tarefaService.alterarStatus(id, status);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + projetoId;
    }

    @GetMapping("/deletar/{id:[0-9]+}")
    public String deletar(@PathVariable("id") Long id, @RequestParam("projetoId") Long projetoId) {
        try {
            tarefaService.deletar(id);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + projetoId;
    }
}