package com.gestaoprojetos.controller;

import com.gestaoprojetos.model.Projeto;
import com.gestaoprojetos.model.Tarefa;
import com.gestaoprojetos.enums.Perfil;
import com.gestaoprojetos.enums.StatusProjeto;
import com.gestaoprojetos.enums.StatusTarefa;
import com.gestaoprojetos.service.ProjetoService;
import com.gestaoprojetos.service.UsuarioService;
import com.gestaoprojetos.service.EquipeService;
import com.gestaoprojetos.service.TarefaService;
import com.gestaoprojetos.service.RelatorioProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/projetos")
public class ProjetoController {

    private final ProjetoService projetoService;
    private final UsuarioService usuarioService;
    private final EquipeService equipeService;
    private final TarefaService tarefaService;
    private final RelatorioProjetoService relatorioProjetoService;

    @Autowired
    public ProjetoController(ProjetoService projetoService,
                             UsuarioService usuarioService,
                             EquipeService equipeService,
                             TarefaService tarefaService,
                             RelatorioProjetoService relatorioProjetoService) {
        this.projetoService = projetoService;
        this.usuarioService = usuarioService;
        this.equipeService = equipeService;
        this.tarefaService = tarefaService;
        this.relatorioProjetoService = relatorioProjetoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("projetos", projetoService.listarTodos());
        return "projetos/lista";
    }

    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        model.addAttribute("projeto", new Projeto());
        model.addAttribute("statusOpcoes", StatusProjeto.values());

        model.addAttribute("gerentes", usuarioService.listarPorPerfil(Perfil.GERENTE));
        model.addAttribute("administradores", usuarioService.listarPorPerfil(Perfil.ADMINISTRADOR));
        return "projetos/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("projeto") Projeto projeto, Model model) {
        try {
            projetoService.salvar(projeto);
            return "redirect:/projetos";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("statusOpcoes", StatusProjeto.values());
            model.addAttribute("gerentes", usuarioService.listarPorPerfil(Perfil.GERENTE));
            model.addAttribute("administradores", usuarioService.listarPorPerfil(Perfil.ADMINISTRADOR));
            return "projetos/formulario";
        }
    }

    @GetMapping("/{id:[0-9]+}")
    public String visualizarDetalhes(@PathVariable("id") Long id, Model model) {
        try {
            Projeto projeto = projetoService.buscarPorId(id);
            model.addAttribute("projeto", projeto);
            model.addAttribute("tarefas", tarefaService.listarPorProjeto(id));
            model.addAttribute("relatorios", relatorioProjetoService.listarPorProjeto(id));
            model.addAttribute("equipesDisponiveis", equipeService.listarTodos());

            Tarefa novaTarefa = new Tarefa();
            novaTarefa.setProjeto(projeto);
            novaTarefa.setDataCriacao(LocalDate.now());
            model.addAttribute("novaTarefa", novaTarefa);
            model.addAttribute("statusTarefaOpcoes", StatusTarefa.values());
            model.addAttribute("colaboradores", usuarioService.listarTodos());

            return "projetos/detalhes";
        } catch (IllegalArgumentException e) {
            return "redirect:/projetos";
        }
    }

    @PostMapping("/{id:[0-9]+}/alocar-equipe")
    public String alocarEquipe(@PathVariable("id") Long id, @RequestParam("equipeId") Long equipeId) {
        try {
            projetoService.alocarEquipe(id, equipeId);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + id;
    }

    @PostMapping("/{id:[0-9]+}/desalocar-equipe")
    public String desalocarEquipe(@PathVariable("id") Long id, @RequestParam("equipeId") Long equipeId) {
        try {
            projetoService.desalocarEquipe(id, equipeId);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + id;
    }

    @GetMapping("/deletar/{id:[0-9]+}")
    public String deletar(@PathVariable("id") Long id) {
        try {
            projetoService.deletar(id);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos";
    }
}