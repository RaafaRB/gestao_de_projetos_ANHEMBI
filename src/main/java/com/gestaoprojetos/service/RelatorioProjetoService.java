package com.gestaoprojetos.service;

import com.gestaoprojetos.model.RelatorioProjeto;
import com.gestaoprojetos.model.Projeto;
import com.gestaoprojetos.repository.RelatorioProjetoRepository;
import com.gestaoprojetos.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class RelatorioProjetoService {

    private final RelatorioProjetoRepository relatorioProjetoRepository;
    private final ProjetoRepository projetoRepository;

    @Autowired
    public RelatorioProjetoService(RelatorioProjetoRepository relatorioProjetoRepository,
                                   ProjetoRepository projetoRepository) {
        this.relatorioProjetoRepository = relatorioProjetoRepository;
        this.projetoRepository = projetoRepository;
    }

    public List<RelatorioProjeto> listarPorProjeto(Long projetoId) {
        Projeto projeto = projetoRepository.findById(projetoId)
                .orElseThrow(() -> new IllegalArgumentException("Projeto não encontrado com ID: " + projetoId));
        return relatorioProjetoRepository.findByProjeto(projeto);
    }

    public RelatorioProjeto gerarRelatorio(Long projetoId, String resumoProgresso) {
        Projeto projeto = projetoRepository.findById(projetoId)
                .orElseThrow(() -> new IllegalArgumentException("Projeto não encontrado com ID: " + projetoId));

        RelatorioProjeto relatorio = new RelatorioProjeto();
        relatorio.setProjeto(projeto);
        relatorio.setDataGeracao(LocalDate.now());
        relatorio.setResumoProgresso(resumoProgresso);

        return relatorioProjetoRepository.save(relatorio);
    }
}