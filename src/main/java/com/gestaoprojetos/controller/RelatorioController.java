package com.gestaoprojetos.controller;

import com.gestaoprojetos.service.RelatorioProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/projetos/{projetoId:[0-9]+}/relatorios")
public class RelatorioController {

    private final RelatorioProjetoService relatorioProjetoService;

    @Autowired
    public RelatorioController(RelatorioProjetoService relatorioProjetoService) {
        this.relatorioProjetoService = relatorioProjetoService;
    }

    @PostMapping("/gerar")
    public String gerarRelatorio(@PathVariable("projetoId") Long projetoId,
                                 @RequestParam("resumoProgresso") String resumoProgresso) {
        try {
            relatorioProjetoService.gerarRelatorio(projetoId, resumoProgresso);
        } catch (IllegalArgumentException e) {

        }
        return "redirect:/projetos/" + projetoId;
    }
}