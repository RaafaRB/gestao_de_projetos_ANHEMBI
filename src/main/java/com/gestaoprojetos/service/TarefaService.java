package com.gestaoprojetos.service;

import com.gestaoprojetos.model.Tarefa;
import com.gestaoprojetos.model.Projeto;
import com.gestaoprojetos.enums.StatusTarefa;
import com.gestaoprojetos.repository.TarefaRepository;
import com.gestaoprojetos.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final ProjetoRepository projetoRepository;

    @Autowired
    public TarefaService(TarefaRepository tarefaRepository, ProjetoRepository projetoRepository) {
        this.tarefaRepository = tarefaRepository;
        this.projetoRepository = projetoRepository;
    }

    public List<Tarefa> listarPorProjeto(Long projetoId) {
        Projeto projeto = projetoRepository.findById(projetoId)
                .orElseThrow(() -> new IllegalArgumentException("Projeto não encontrado com ID: " + projetoId));
        return tarefaRepository.findByProjeto(projeto);
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarefa não encontrada com ID: " + id));
    }

    public Tarefa salvar(Tarefa tarefa) {
        if (tarefa.getDataCriacao() != null && tarefa.getDataLimite() != null) {
            if (tarefa.getDataLimite().isBefore(tarefa.getDataCriacao())) {
                throw new IllegalArgumentException("A data limite não pode ser anterior à data de criação.");
            }
        }
        return tarefaRepository.save(tarefa);
    }

    public void deletar(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }

    public void alterarStatus(Long id, StatusTarefa novoStatus) {
        Tarefa tarefa = buscarPorId(id);
        tarefa.setStatus(novoStatus);
        tarefaRepository.save(tarefa);
    }
}